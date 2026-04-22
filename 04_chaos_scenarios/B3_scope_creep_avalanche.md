# B3: "Scope Creep Avalanche"

**Category:** Behavior Chaos
**Difficulty:** 3 (Medium)
**Chat Channel:** #sprint-planning
**Tags:** scope-creep, sprint-management, stakeholders

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| karen | Karen | VP of Product | 👔 |
| tom | Tom | Scrum Master | 📋 |
| nina | Nina | Frontend Developer | 🎨 |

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

> You're mid-sprint. Everything was planned, estimated, and committed. Then Karen, the VP of Product, walked into the standup with "just one small request." That request turned into three. Then five. Your test plan is melting. The sprint is collapsing. And nobody seems worried except you.

---

## Round 1: The "Small" Request

### Chat Messages

| Character | Message |
|-----------|---------|
| karen 👔 | Hey team! The CEO saw a competitor's feature and wants us to add a "quick share" button to the dashboard. Super simple — just a button. Can we squeeze it into this sprint? |
| tom 📋 | Hmm, sprint is pretty full. But it's just a button, right? @Nina how long? |
| nina 🎨 | The button is easy. But the sharing logic needs a new API endpoint and permission checks. That's not "just a button." |

### Reminder
> VP wants to add a feature mid-sprint. Dev says it's bigger than it looks.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Nina's right — this needs new test cases for permissions, API, and sharing flows. We should scope it properly for next sprint." | "If the API endpoint is already partially built, we could add the button now and test the sharing flow as a fast-follow." |
| Quality | +10 | -5 |
| Dev Trust | +10 | +5 |
| PM (King) | -10 | +10 |
| Deadline | -5 | -5 |

### QA Insight
> **LEFT:** Pushing back on scope creep protects sprint quality. But saying "next sprint" to a VP requires political capital. Make sure you frame it as "doing it right" not "refusing to do it."
>
> **RIGHT:** Partial delivery can work if the boundaries are clear. The risk is "fast-follow" becoming "never-follow."

---

## Round 2: The Second Request

### Chat Messages

| Character | Message |
|-----------|---------|
| karen 👔 | Great news — the CEO also wants to add dark mode before the investor demo next week. It's mostly CSS, right? |
| nina 🎨 | "Mostly CSS" is what people say when they've never implemented dark mode. Every component needs a theme variant. There are 47 screens. |
| tom 📋 | @QA_Knight this is going to affect your test coverage for sure. What's the impact? |

### Reminder
> Second feature request. Your test plan is already stretched thin.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Dark mode touches every screen. I'd need to double my test matrix. That's not possible in this sprint without cutting something." | "We could do dark mode for the 5 most-visible screens only. I'll test those and we ship the rest in a follow-up." |
| Quality | +10 | -5 |
| Dev Trust | +5 | +10 |
| PM (King) | -15 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Being honest about testing limitations builds credibility. But when you say "not possible," have an alternative ready.
>
> **RIGHT:** Scoping to high-impact screens is smart prioritization. Just make sure "follow-up" has a real ticket and date.

---

## Round 3: The Cut Debate

### Chat Messages

| Character | Message |
|-----------|---------|
| tom 📋 | Okay, we're over capacity. Something has to give. We can either cut the analytics dashboard or reduce testing time. |
| karen 👔 | Analytics is a board-level commitment. We absolutely cannot cut that. |
| nina 🎨 | If we cut testing time, I'm going to be the one fixing production bugs at 11 PM. |

### Reminder
> The team wants to cut testing time to fit everything in the sprint.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Cutting testing time means shipping bugs to users. I'd rather cut scope and deliver what we have with confidence." | "I can prioritize critical path testing and skip edge cases. We ship faster but accept some risk." |
| Quality | +15 | -10 |
| Dev Trust | +5 | +5 |
| PM (King) | -15 | +10 |
| Deadline | +5 | +10 |

### QA Insight
> **LEFT:** Protecting testing time shows you understand quality's value. But you need to propose WHAT to cut — don't just say "cut scope" without specifics.
>
> **RIGHT:** Risk-based testing is a legitimate strategy. The key is documenting what you skipped and why, so no one is surprised.

---

## Round 4: The Estimation Trap

### Chat Messages

| Character | Message |
|-----------|---------|
| karen 👔 | I talked to the CEO. The share button, dark mode for top screens, and analytics all need to ship. How about your team works a bit extra this weekend? |
| tom 📋 | I can't force overtime. But if people volunteer... |
| nina 🎨 | I've already worked the last 3 weekends. I'm not volunteering. |

### Reminder
> VP is pushing for overtime to fit everything. Team is burning out.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Overtime leads to mistakes. Tired developers write buggy code and tired QA misses bugs. We should negotiate scope, not hours." | "I can work Saturday to get the critical test cases done. But the team needs to commit to no more changes after that." |
| Quality | +5 | -5 |
| Dev Trust | +10 | -10 |
| PM (King) | -10 | +15 |
| Deadline | -10 | +15 |

### QA Insight
> **LEFT:** Protecting the team from burnout is a QA responsibility too. Exhausted teams produce more bugs than any test can catch.
>
> **RIGHT:** Volunteering shows commitment, but it sets a precedent. If you work one weekend, you'll be expected to work every weekend.

---

## Round 5: The Demo Prep

### Chat Messages

| Character | Message |
|-----------|---------|
| karen 👔 | Investor demo is in 2 days. I need a demo environment that's polished. Can QA make sure the happy path works perfectly? |
| nina 🎨 | The share button has a bug where it crashes if the user has no profile picture. It's an edge case but it could happen during the demo. |
| tom 📋 | Can we hard-code a demo account with a profile pic to avoid it? |

### Reminder
> The team wants to hide a known bug for the investor demo.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We should fix the bug. Hiding issues from investors is a slippery slope. What if they click something unexpected?" | "A demo account is fine for a demo. But I'm filing the bug as P2 and it ships fixed next sprint. Deal?" |
| Quality | +15 | -5 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +15 |
| Deadline | -15 | +5 |

### QA Insight
> **LEFT:** Integrity matters, but demos are controlled environments. The real risk is that "demo hacks" become permanent solutions.
>
> **RIGHT:** Pragmatic compromise. The P2 ticket ensures the fix doesn't get forgotten. QA's job isn't to block demos — it's to ensure honesty.

---

## Round 6: The Sprint Review

### Chat Messages

| Character | Message |
|-----------|---------|
| tom 📋 | Sprint review time. We shipped the share button (partially), dark mode (5 screens), and analytics. But we have 4 known bugs and zero edge case testing. |
| karen 👔 | The CEO loved the demo! He wants to push this to production ASAP. |
| nina 🎨 | I'm not comfortable with those 4 bugs going to production. Two of them affect checkout. |

### Reminder
> CEO wants immediate production push. 4 known bugs exist, 2 on checkout.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Two bugs affect checkout — that's revenue-impacting. We need to fix those before any production push." | "Ship the analytics and dark mode now. Hold the share button until the checkout bugs are fixed. Partial release." |
| Quality | +10 | +5 |
| Dev Trust | -5 | +10 |
| PM (King) | -15 | +5 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Blocking a CEO-requested push is career-defining. You better have the data to back it up — bug severity, user impact, revenue risk.
>
> **RIGHT:** Partial releases are QA's secret weapon. You ship what's safe, hold what's not, and everyone gets something.

---

## Endings

### Chaos Resolved (all meters survived)

> The sprint was messy. Scope crept in, deadlines shifted, and plans changed three times. But you held the line where it mattered — checkout bugs were fixed before production, the demo went smoothly, and the team didn't burn out. Karen told the CEO, "Our QA team kept us honest without slowing us down." Tom gave you a shout-out in the retro. Nina sent you a Slack message: "Thanks for having my back."

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You said yes to everything — cut testing, skipped edge cases, ignored bugs. The share button crashed in production for 3% of users. The analytics dashboard showed wrong numbers to the board. Karen's email to the CTO: "QA didn't catch any of this." |
| Quality | 100% | You demanded full regression for every change, blocked the demo, and insisted on testing all 47 screens for dark mode. The sprint delivered nothing. Karen told the board, "Our QA process is preventing us from shipping." The CTO scheduled a process review. Your process. |
| Dev Trust | 0% | You rewrote Nina's test data, questioned Tom's estimates publicly, and CC'd Karen on every bug report. Nina started merging PRs without waiting for your review. Tom removed QA from sprint planning. You were still invited — but nobody listened. |
| Dev Trust | 100% | "Nina says it's fine? Ship it. Tom says we have capacity? Sure." You deferred every decision to the team. When the bugs hit production, the retro conclusion was: "QA provided no independent verification." Your role was redefined to "test automation maintainer." |
| PM (King) | 0% | You said no to the share button, no to dark mode, no to overtime, and no to the demo compromise. Karen stopped inviting you to meetings. Your manager got a call: "Is your QA person a team player? Because from where I sit, they're just a blocker." |
| PM (King) | 100% | You agreed to every request — share button, dark mode, overtime, demo hacks. Sprint velocity became meaningless. The team burned out, quality tanked, and when the board asked why the product was buggy, Karen said, "QA approved every release." |
| Deadline | 0% | "Let's take one more day" turned into one more week. The competitor launched first. The investors asked why the demo features weren't live yet. Karen's answer: "Testing delays." Whether it was fair or not didn't matter. |
| Deadline | 100% | Everything shipped at once — untested, unpolished, unfinished. Dark mode had white text on white backgrounds. The share button shared the wrong content. Analytics showed data from staging. The tech blog headline: "How not to ship a product update." |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 60 | 40 | 45 |
| R2 | 70 | 65 | 25 | 35 |
| R3 | 85 | 70 | 10 | 40 |
| R4 | 90 | 80 | **0** ☠️ | 30 |

**Result:** FIRED at Round 4. PM hits 0%.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 45 | 55 | 60 | 45 |
| R2 | 40 | 65 | 70 | 50 |
| R3 | 30 | 70 | 80 | 60 |
| R4 | 25 | 60 | 95 | 75 |
| R5 | 20 | 70 | **100+** ☠️ | 80 |

**Result:** FIRED at Round 5. PM hits 100%.

### Winning Path: R, R, L, L, R, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 45 | 55 | 60 | 45 |
| R2 | 40 | 65 | 70 | 50 |
| R3 | 55 | 70 | 55 | 55 |
| R4 | 60 | 80 | 45 | 45 |
| R5 | 55 | 90 | 60 | 50 |
| R6 | 60 | **100** ☠️ | 65 | 55 |

**Result:** FIRED barely! DevTrust hits exactly 100. Need to adjust.

### Winning Path: R, L, R, L, R, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 45 | 55 | 60 | 45 |
| R2 | 55 | 60 | 45 | 35 |
| R3 | 45 | 65 | 55 | 45 |
| R4 | 50 | 75 | 45 | 35 |
| R5 | 45 | 85 | 60 | 40 |
| R6 | 50 | 95 | 65 | 45 |

**Result:** SURVIVED! DevTrust at 95 is dangerously high but survives. Tight game.

### Winning Path: L, R, R, L, R, L
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 60 | 40 | 45 |
| R2 | 55 | 70 | 50 | 50 |
| R3 | 45 | 75 | 60 | 60 |
| R4 | 50 | 85 | 50 | 50 |
| R5 | 45 | 95 | 65 | 55 |
| R6 | 55 | 90 | 50 | 45 |

**Result:** SURVIVED! DevTrust at 90 is high but safe. Good balanced finish.
