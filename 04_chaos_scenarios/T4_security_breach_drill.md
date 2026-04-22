# T4: "Security Breach Drill"

**Category:** Technical Chaos
**Difficulty:** 5 (Hard)
**Chat Channel:** #security-incident
**Tags:** security-testing, vulnerability, incident-response

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| zara | Zara | Security Engineer | 🔒 |
| leo | Leo | VP of Engineering | 🏛️ |
| jake | Jake | Full-Stack Developer | 💻 |

---

## Starting Meters

| Meter | Value |
|-------|-------|
| Quality | 50% |
| Dev Trust | 50% |
| PM (King) | 50% |
| Deadline | 50% |

---

## Intro Text

> Zara from security just dropped a bomb in Slack: a penetration test found an SQL injection vulnerability in the user search API. It's been in production for 8 months. No evidence of exploitation — yet. Leo wants it fixed silently before anyone notices. Jake says it's a false positive. You have 24 hours before the pen test report goes to the board. The clock is ticking.

---

## Round 1: The Disclosure

### Chat Messages

| Character | Message |
|-----------|---------|
| zara 🔒 | The pen test found a SQL injection in /api/users/search. I've confirmed it — you can extract the entire users table including hashed passwords. This is critical severity. |
| jake 💻 | I wrote that endpoint 8 months ago. It uses parameterized queries. Are you sure this isn't a false positive? |
| leo 🏛️ | Board meeting is in 24 hours. If this is real, we need to fix it before the report lands on the CEO's desk. |

### Reminder
> Critical SQL injection found. Dev says false positive. VP wants it quiet.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Zara, can you share the exact payload that exploits the vulnerability? Let's verify together with Jake before we react." | "If Zara confirmed it, we should treat it as real. Start the fix now and verify the exploit later." |
| Quality | +5 | +10 |
| Dev Trust | +10 | -10 |
| PM (King) | -5 | +10 |
| Deadline | -5 | +5 |

### QA Insight
> **LEFT:** Verifying together builds trust and prevents false alarms. But verification takes time — time an attacker might use.
>
> **RIGHT:** Treating every security report as real until proven otherwise is the safe approach. But skipping verification can lead to panic-driven fixes that introduce new bugs.

---

## Round 2: The Scope Assessment

### Chat Messages

| Character | Message |
|-----------|---------|
| jake 💻 | Okay, I see it. The search endpoint has a dynamic query builder that bypasses the ORM. It was a "temporary" fix I added for a complex filter last year. |
| zara 🔒 | I scanned the codebase. There are 3 more endpoints using the same dynamic query builder. All are likely vulnerable. |
| leo 🏛️ | Four vulnerable endpoints?! How did this pass code review? |

### Reminder
> 4 vulnerable endpoints found. All using the same unsafe pattern.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need to fix all 4 endpoints. Patching one and leaving three open is pointless — an attacker will find the others." | "Fix the search endpoint first — it's the most exploitable. Ship that hotfix now. Address the other 3 in a follow-up." |
| Quality | +10 | -5 |
| Dev Trust | +5 | +5 |
| PM (King) | -15 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Comprehensive fixes prevent partial security. But fixing 4 endpoints takes 4x longer and 4x the testing.
>
> **RIGHT:** Shipping the highest-risk fix first is smart triage. But "follow-up" on security patches has a history of being deprioritized once the panic subsides.

---

## Round 3: The Customer Data Question

### Chat Messages

| Character | Message |
|-----------|---------|
| zara 🔒 | I checked the access logs. No evidence of exploitation — but our logs only go back 30 days. The vulnerability existed for 8 months. |
| leo 🏛️ | So we can't prove nobody exploited it. Do we need to notify customers? GDPR says we have 72 hours if there's a breach. |
| jake 💻 | There's no breach! No evidence of data access. Notifying customers would be a PR disaster for nothing. |

### Reminder
> No evidence of exploit, but 5 months of logs are missing. GDPR notification?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "No evidence of breach isn't the same as no breach. We should consult legal about GDPR obligations and prepare a notification just in case." | "Let's focus on fixing the vulnerability first. We can assess notification obligations after we've secured the system." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +10 |
| PM (King) | -15 | +5 |
| Deadline | -5 | +5 |

### QA Insight
> **LEFT:** "Better safe than sorry" with GDPR is expensive but correct. Fines for non-notification are up to 4% of global revenue.
>
> **RIGHT:** Fixing the vulnerability IS the priority. But don't let "we'll assess after" become "we never assessed." Set a hard deadline for the legal review.

---

## Round 4: The Fix Review

### Chat Messages

| Character | Message |
|-----------|---------|
| jake 💻 | Fix is ready. I replaced all dynamic queries with parameterized queries through the ORM. But I had to change the search logic — the complex filter now works differently. |
| zara 🔒 | I'll need to re-run the pen test against the fix. That takes about 3 hours. |
| leo 🏛️ | We have 12 hours until the board meeting. 3 hours for pen test, 2 hours for deploy. That leaves 7 hours of buffer. |

### Reminder
> Fix changes search logic. Pen test rerun takes 3 hours. 12 hours until board meeting.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "I need to regression test the search feature too. The logic changed — we need to make sure we didn't break functionality while fixing security." | "Zara's pen test covers the security fix. Search is a non-critical feature — any functional regressions can be fixed after the security patch." |
| Quality | +15 | -10 |
| Dev Trust | -10 | +10 |
| PM (King) | -5 | +5 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Security fixes that break functionality create new problems. Users will complain about broken search, which draws attention to the "quiet" fix.
>
> **RIGHT:** Prioritizing security over functionality makes sense in a crisis. But if search breaks, users will investigate why, potentially discovering the vulnerability.

---

## Round 5: The Deployment Decision

### Chat Messages

| Character | Message |
|-----------|---------|
| zara 🔒 | Pen test passed. All 4 endpoints are clean. But I found something else — the password hashing uses SHA-256 without salting. It's not the SQL injection, but it's still a vulnerability. |
| jake 💻 | That's a separate issue! We can't fix password hashing in a hotfix — that requires migrating every user's password. |
| leo 🏛️ | Is the SHA-256 thing in the pen test report too? |

### Reminder
> New vulnerability found during the fix. Separate issue but same pen test report.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need to disclose both vulnerabilities to the board. Fixing one and hiding the other undermines trust if it comes out later." | "The hashing issue is low severity — no one has the hashed passwords unless they exploit the SQL injection, which we just fixed. Address it next quarter." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +10 |
| PM (King) | -15 | +15 |
| Deadline | -5 | +5 |

### QA Insight
> **LEFT:** Full disclosure builds credibility. Boards appreciate teams that surface problems proactively rather than playing whack-a-mole.
>
> **RIGHT:** Prioritization is legitimate. But "next quarter" for security vulnerabilities often means "never." Create the ticket with a hard deadline.

---

## Round 6: The Board Prep

### Chat Messages

| Character | Message |
|-----------|---------|
| leo 🏛️ | Hotfix is deployed. Board meeting is in 3 hours. I'm preparing the security briefing. How should we frame this? |
| zara 🔒 | Honestly: we found a critical vulnerability, we fixed it within 24 hours, and we're implementing process changes to prevent it from happening again. |
| jake 💻 | Can we... not mention the 8 months part? "Found and fixed" sounds better than "sat in production for 8 months." |

### Reminder
> Board meeting in 3 hours. How transparent should the team be?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Full transparency. Include the 8 months. Propose a quarterly security audit to show we're taking systemic action, not just patching holes." | "Focus on the response: found, confirmed, fixed in 24 hours. The 8 months is a process issue we address in the retro, not the board room." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +5 |
| PM (King) | -15 | +15 |
| Deadline | +5 | +5 |

### QA Insight
> **LEFT:** Boards respect teams that own their mistakes. Hiding the timeline and getting caught later is 10x worse than being upfront now.
>
> **RIGHT:** Framing matters. The board cares about response capability, not blame. But omitting facts is a slippery slope — if the 8 months comes out later, trust is destroyed.

---

## Endings

### Chaos Resolved (all meters survived)

> The SQL injection was patched across all 4 endpoints. The pen test re-run was clean. The board heard the truth — vulnerability existed for 8 months, fixed in 24 hours, and the team proposed quarterly security audits. The CEO said, "I'm more impressed by how you handled this than I am concerned about how it happened." Jake implemented a pre-commit hook that flags dynamic query patterns. Zara said, "This is the first time a QA person actually understood the security implications. You asked the right questions."

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You approved the fix without regression testing and skipped the second pen test. The hotfix introduced a new vulnerability — Jake's ORM changes had a different injection vector. Zara found it the day after the board meeting. The CEO's follow-up email: "I thought you said this was fixed." |
| Quality | 100% | You demanded a full security audit of the entire codebase — all 200+ endpoints — before deploying the hotfix. The SQL injection sat in production for 2 more weeks while you audited. During that time, a real attacker found it. The breach notification went to 50,000 users. |
| Dev Trust | 0% | You publicly blamed Jake in the incident channel, forwarded his "temporary fix" comment to Leo, and demanded that all of Jake's code be audited. Jake's response: "If you're going to throw me under the bus, I'll stop writing code that anyone has to review." He submitted his resignation that Friday. |
| Dev Trust | 100% | "Jake says it's a false positive? Maybe Zara's test was wrong." You sided with the developer over the security engineer. The vulnerability stayed in production for another 3 months until a real attacker exploited it and extracted 12,000 user records. |
| PM (King) | 0% | You insisted on full GDPR notification, disclosed both vulnerabilities to the board, demanded a 2-week code freeze for a security audit, and proposed quarterly pen tests. Leo said, "QA turned a 24-hour fix into a company-wide crisis. The board is now questioning whether our entire platform is secure." |
| PM (King) | 100% | You helped Leo craft a board presentation that minimized the vulnerability, omitted the 8-month timeline, and described the hashing issue as "minor." Two months later, a security researcher published both vulnerabilities on their blog. The headline: "Company knew about critical security flaw for 10 months and told investors it was a minor issue." |
| Deadline | 0% | Full regression test: 6 hours. Full pen test: 3 hours. Legal review: 2 hours. Stakeholder alignment: 3 hours. The board meeting happened without the fix being deployed. Leo presented the vulnerability as "identified and in progress." The board demanded daily updates. The fix shipped 4 days later. |
| Deadline | 100% | You pushed Jake to commit the fix in 2 hours, skipped the pen test rerun, and deployed directly to production. The fix had a typo in the SQL parameter binding. For 45 minutes, the search endpoint returned an empty result for every query. Customer support received 200 calls. The "quiet fix" became the loudest incident of the quarter. |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 45 |
| R2 | 65 | 65 | 30 | 35 |
| R3 | 75 | 60 | 15 | 30 |
| R4 | 90 | 50 | 10 | 15 |
| R5 | **100** ☠️ | 45 | -5 | 10 |

**Result:** FIRED at Round 5. Quality hits 100. PM would also hit 0.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 40 | 60 | 55 |
| R2 | 55 | 45 | 70 | 60 |
| R3 | 50 | 55 | 75 | 65 |
| R4 | 40 | 65 | 80 | 75 |
| R5 | 35 | 75 | 95 | 80 |
| R6 | 30 | 80 | **100+** ☠️ | 85 |

**Result:** FIRED at Round 6. PM hits 100+.

### Winning Path: R, L, R, L, R, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 40 | 60 | 55 |
| R2 | 70 | 45 | 45 | 45 |
| R3 | 65 | 55 | 50 | 50 |
| R4 | 80 | 45 | 45 | 35 |
| R5 | 75 | 55 | 60 | 40 |
| R6 | 70 | 60 | 75 | 45 |

**Result:** SURVIVED! Tight but balanced. Deadline at 35 mid-game was risky.

### Winning Path: R, R, R, L, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 40 | 60 | 55 |
| R2 | 55 | 45 | 70 | 60 |
| R3 | 50 | 55 | 75 | 65 |
| R4 | 65 | 45 | 70 | 50 |
| R5 | 75 | 40 | 55 | 45 |
| R6 | 70 | 45 | 70 | 50 |

**Result:** SURVIVED! Dev Trust at 40 is low but survivable. Hard scenario.

### Winning Path: L, R, R, R, L, L
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 45 |
| R2 | 50 | 65 | 55 | 50 |
| R3 | 45 | 75 | 60 | 55 |
| R4 | 35 | 85 | 65 | 65 |
| R5 | 45 | 80 | 50 | 60 |
| R6 | 55 | 75 | 35 | 65 |

**Result:** SURVIVED! Quality dipped to 35 but recovered. Good difficulty 5 challenge.
