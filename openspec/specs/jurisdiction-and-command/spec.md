# jurisdiction-and-command Specification

## Purpose

Define how the design explains who can act for an institution, which orders reach each participant and how authority changes. These scenarios describe future behavior.

## Requirements

### Requirement: Authority for a particular action
The design SHALL evaluate the actor, capacity, principal, action, target, jurisdiction, resources, time and applicable grants or restrictions. It SHALL distinguish office from tenure, rank, title, capability, practical control, influence and perceived authority.

#### Scenario: A district gains a city
- **WHEN** a city enters Xun Yu's district and he gains authority to transfer supplies while appointments remain reserved
- **THEN** the new boundary and his rank alone grant no power to replace the governor
- **WHEN** the governor leaves and a clan controls access to local warehouses
- **THEN** preserve the office through any confirmed vacancy without appointing the clan or assuming the former holder still governs

### Requirement: Delegation and decision control
The design SHALL trace each mandate to its source, limits, duration, reserved matters, reporting and permitted onward grants. It SHALL distinguish policy, council procedure, institutional authority, player automation settings and native execution.

#### Scenario: An independent commission
- **WHEN** a viceroy delegates routine repairs within a budget and the ruler separately commissions the recipient to negotiate
- **THEN** a change to the repair budget triggers review of dependent grants while the separate commission keeps its own terms

#### Scenario: A council supports a nomination
- **WHEN** an advisory council backs a nominee and the player enables automated administration
- **THEN** the reserved appointment still requires the ruler's decision and a supported execution path
- **AND** a council empowered to decide another matter can do so under its own procedure

### Requirement: Orders and conflicts
The design SHALL preserve intended force, authorship, authenticity, effective time, transmission, responses and outcomes independently. It SHALL distinguish applicable precedence from the recipient's understanding and choice.

#### Scenario: Two superiors
- **WHEN** a commander orders an advance and a civil supervisor requests the governor's return
- **THEN** consider each mandate, scope, urgency, applicable priority and known instructions without resolving the conflict by rank or arrival order alone
- **AND** allow clarification, appeal or an unresolved conflict

#### Scenario: An altered authorization
- **WHEN** a courier changes permission to use funds into an apparent demand to spend them
- **THEN** preserve the original authorization, delivered claim and recipient's belief without inferring authentic compulsion or completed expenditure

### Requirement: Initiative and accountability
The design SHALL distinguish ordinary discretion, applicable emergency provisions and unauthorized initiative. It SHALL separate contributions, knowledge, opportunity, formal accountability, later judgments and native rewards or sanctions.

#### Scenario: Grain released during a siege
- **WHEN** a governor acts outside his powers, the game confirms distribution and the ruler later pardons him
- **THEN** retain the original overreach, the distribution and the pardon without backdating permission or inferring who deserved credit

### Requirement: Command and scarce resources
The design SHALL preserve concurrent duties, dated military roles and limits on forces independently of ownership, payment, supply and allegiance. It SHALL distinguish requests, commitments and planning reservations from actual balances and settlement.

#### Scenario: A borrowed contingent
- **WHEN** a clan lends troops for local defense and a governor commands them under Cao Ren
- **THEN** the assignment alone grants neither ownership, permission to deploy elsewhere nor control of the governor's civil appointments

#### Scenario: Competing claims on grain
- **WHEN** 10,000 grain includes 3,000 protected, 2,000 allocated to the garrison and 4,000 committed to an expedition with no overlap or deductions
- **THEN** only 1,000 remains uncommitted and a new request for 3,000 requires reconsideration
- **WHEN** the game deducts the expedition's 4,000 once
- **THEN** reconcile the commitment so the same 4,000 is counted only once

### Requirement: Changes of authority and perspective
The design SHALL reassess pending work, acting powers, resources and notifications on changes of authority. It SHALL restore dated mandates, orders, consequences, knowledge and pending work on the selected continuation.

#### Scenario: A governor returns
- **WHEN** an acting administrator may pay routine expenses and the governor returns with an empty task display
- **THEN** verify the acting term, current permissions, availability and resumption of each duty independently

#### Scenario: A delayed revocation
- **WHEN** a day 1 grant ends on day 5 and Guo Jia learns of the revocation on day 10
- **THEN** he can issue an order in good faith on day 7 without current authority and any day 8 transfer requires separate confirmation
- **WHEN** the campaign returns to day 6
- **THEN** retain the original grant, effective revocation, delayed message and mistaken belief while excluding the later order, transfer, investigation and verdict
- **AND** revalidate pending actions and prevent duplicate dispatch while completion remains unresolved
