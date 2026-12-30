// Run from the contract root. See "Maintain Phase 0B decisions" in openspec/README.md.
import { globSync, readFileSync } from 'node:fs'
import { dirname, join } from 'node:path'

const root = 'docs/architecture'
const pages = new Map()
const definitions = new Map()

function record(map, id, owner) {
  if (map.has(id)) throw new Error(`Duplicate D${id} in ${map.get(id)} and ${owner}`)
  map.set(id, owner)
}

for (const file of globSync('**/*.md', { cwd: root })) {
  const text = readFileSync(join(root, file), 'utf8')
  pages.set(file, text)
  // Definitions occur in both paragraphs and table cells. Plain references do not count.
  for (const [, id] of text.matchAll(/(?:^|\|)\s*\*\*D([1-9]\d*) · /gm)) {
    record(definitions, Number(id), file)
  }
}

// The domain table points to topic tables. Each topic table links its decision pages.
function readIndex(file) {
  const owners = new Map()
  const rows = /^\| \[[^\]]+\]\(([^)]+)\) \| (D\d[^|]*) \|/gm
  for (const [, link, ranges] of pages.get(file).matchAll(rows)) {
    const target = join(dirname(file), link.split('#')[0])
    if (!pages.has(target)) throw new Error(`${file} links to missing owner ${target}`)
    for (const range of ranges.split(', ')) {
      const match = /^D([1-9]\d*)(?:[–-]D([1-9]\d*))?$/.exec(range)
      if (!match) throw new Error(`Invalid range ${range} in ${file}`)
      const start = Number(match[1])
      const end = Number(match[2] ?? match[1])
      if (start > end || !Number.isSafeInteger(end) || end - start > definitions.size) {
        throw new Error(`Invalid bounds ${range} in ${file}`)
      }
      for (let id = start; id <= end; id++) record(owners, id, target)
    }
  }
  if (!owners.size) throw new Error(`Missing decision table in ${file}`)
  return owners
}

const topics = readIndex('domain-overview.md')
const indexed = new Map()
for (const topic of new Set(topics.values())) {
  for (const [id, owner] of readIndex(topic)) {
    if (topics.get(id) !== topic) throw new Error(`Check D${id} in ${topic} and domain-overview.md`)
    record(indexed, id, owner)
  }
}
const allIds = new Set([...definitions.keys(), ...topics.keys()])
for (const id of [...allIds].sort((a, b) => a - b)) {
  if (!definitions.has(id)) throw new Error(`Missing definition for D${id}`)
  if (id > 1 && !definitions.has(id - 1)) throw new Error(`Missing D${id - 1} before D${id}`)
  if (!indexed.has(id)) throw new Error(`D${id} in ${definitions.get(id)} is missing from the decision index`)
  if (indexed.get(id) !== definitions.get(id)) {
    throw new Error(`D${id} indexed under ${indexed.get(id)} but defined in ${definitions.get(id)}`)
  }
}
console.log(`Checked ${definitions.size} Phase 0B decisions and their index entries`)
