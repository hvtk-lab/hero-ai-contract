// Run from the contract root. Verifies each active milestone links a complete 0C Technical Seam
// and that active OpenSpec code/wire/schema changes reference a valid seam.
import { existsSync, globSync, readdirSync, readFileSync } from 'node:fs'
import { join } from 'node:path'

const REQUIRED_SECTIONS = [
  'Baseline in current release',
  'Shared wire pattern',
  'Shared storage and boundaries',
  'Issue handoff',
  'Verification and rollback',
]

function checkSeamFile(relPath) {
  if (!existsSync(relPath)) throw new Error(`Missing 0C technical seam file: ${relPath}`)
  const text = readFileSync(relPath, 'utf8').replace(/\r\n/g, '\n')
  const sections = new Map()
  const matches = [...text.matchAll(/^## (.+)$/gm)]
  for (let i = 0; i < matches.length; i++) {
    const title = matches[i][1].trim()
    const start = matches[i].index + matches[i][0].length
    const end = i + 1 < matches.length ? matches[i + 1].index : text.length
    sections.set(title, text.slice(start, end).trim())
  }
  for (const heading of REQUIRED_SECTIONS) {
    const body = sections.get(heading)
    if (!body) throw new Error(`${relPath} is missing non-empty section "## ${heading}"`)
    if (/\b(TBD|TODO)\b/.test(body)) throw new Error(`${relPath} has unfinished placeholder in "## ${heading}"`)
  }
}

// 1. Every milestone linked under "## Where to stop now" in docs/roadmap.md must link its 0C seam.
const roadmap = readFileSync('docs/roadmap.md', 'utf8').replace(/\r\n/g, '\n')
const stopStart = roadmap.indexOf('## Where to stop now')
if (stopStart < 0) throw new Error('docs/roadmap.md is missing "## Where to stop now"')
const nextHeading = roadmap.indexOf('\n## ', stopStart + 1)
const stopNow = nextHeading < 0 ? roadmap.slice(stopStart) : roadmap.slice(stopStart, nextHeading)
const milestoneIds = [...new Set([...stopNow.matchAll(/\/milestone\/(\d+)\b/g)].map((m) => m[1]))]
if (milestoneIds.length === 0) throw new Error('docs/roadmap.md "## Where to stop now" must link an active milestone')

for (const id of milestoneIds) {
  const linkPattern = new RegExp(`\\(engineering/seams/(milestone-${id}-[a-z0-9-]+\\.md)\\)`)
  const match = stopNow.match(linkPattern)
  if (!match) {
    throw new Error(`docs/roadmap.md links milestone/${id} without a 0C seam link (engineering/seams/milestone-${id}-*.md)`)
  }
  checkSeamFile(join('docs/engineering/seams', match[1]))
}

// 2. Validate every seam file on disk.
const seamFiles = globSync('docs/engineering/seams/milestone-*.md')
for (const file of seamFiles) checkSeamFile(file)

// 3. Every active OpenSpec change touching code/wire/schema paths must link a valid 0C seam.
const changesDir = 'openspec/changes'
let checkedChanges = 0
if (existsSync(changesDir)) {
  for (const entry of readdirSync(changesDir, { withFileTypes: true })) {
    if (!entry.isDirectory() || entry.name === 'archive') continue
    const changeRoot = join(changesDir, entry.name)
    const proposalPath = join(changeRoot, 'proposal.md')
    const designPath = join(changeRoot, 'design.md')
    const proposal = existsSync(proposalPath) ? readFileSync(proposalPath, 'utf8') : ''
    const design = existsSync(designPath) ? readFileSync(designPath, 'utf8') : ''
    if (!/`(?:src|fixtures|schemas|api)\//.test(proposal)) continue
    checkedChanges++
    const combined = `${proposal}\n${design}`
    const seamRef = combined.match(/docs\/engineering\/seams\/(milestone-\d+-[a-z0-9-]+\.md)/)
    if (!seamRef) {
      throw new Error(
        `Active code change ${entry.name} touches code/wire/schema paths without linking docs/engineering/seams/milestone-*.md`,
      )
    }
    checkSeamFile(join('docs/engineering/seams', seamRef[1]))
  }
}

console.log(`Checked ${seamFiles.length} milestone 0C seam(s) and ${checkedChanges} active code change(s)`)
