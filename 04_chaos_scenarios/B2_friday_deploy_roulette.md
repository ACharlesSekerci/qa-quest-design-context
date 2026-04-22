# B2: "Friday Deploy Roulette"

**Category:** Behavior Chaos
**Difficulty:** 2 (Easy)
**Chat Channel:** #deployments
**Tags:** deployments, risk-management, monitoring

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| dave | Dave | DevOps Engineer | 🔧 |
| lisa | Lisa | Engineering Manager | 👑 |
| raj | Raj | Backend Developer | 💻 |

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

> It's Friday at 2 PM. Lisa just announced the team needs to deploy the new payment integration today — marketing already promised it to customers for Monday. Dave says the pipeline is green. Raj just pushed a "small last-minute fix." Everything is fine. Probably. Welcome to Friday Deploy Roulette.

---

## Round 1: The Friday Plan

### Chat Messages

| Character | Message |
|-----------|---------|
| lisa 👑 | Team, we need to ship the payment integration today. Marketing already announced Monday availability to enterprise clients. |
| dave 🔧 | Pipeline is green. I can deploy to production in 30 minutes. |
| raj 💻 | I just pushed a last-minute fix for a timezone edge case. Should be fine. |

### Reminder
> Last-minute code change + Friday deploy. What could go wrong?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Can we see Raj's test results for that last commit before we deploy?" | "Pipeline is green, let's move. We can verify in staging." |
| Quality | +5 | -5 |
| Dev Trust | +5 | +10 |
| PM (King) | -10 | +10 |
| Deadline | -5 | +5 |

### QA Insight
> **LEFT:** Reviewing last-minute changes before deploy is standard practice. Small delays now prevent big rollbacks later.
>
> **RIGHT:** Trusting CI/CD pipelines is fine — that's why they exist. But "last-minute fixes" are the #1 cause of Friday incidents.

---

## Round 2: The Flaky Test

### Chat Messages

| Character | Message |
|-----------|---------|
| dave 🔧 | Heads up — Raj's commit has one test failing. It's the same flaky test that's been intermittent for weeks. |
| raj 💻 | It's a known flaky test. Passes on re-run every time. I've verified the feature manually. |

### Reminder
> A test is failing, but the team says it's "known flaky."

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Fix the flaky test before we deploy. We can't normalize ignoring failures." | "Re-run the pipeline. If it passes on retry, we proceed." |
| Quality | +15 | -5 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +5 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Flaky tests erode trust in the entire test suite. But fixing them right before a deploy is terrible timing.
>
> **RIGHT:** Re-running is pragmatic but masks the root cause. Track flaky tests separately — don't let them become invisible.

---

## Round 3: The Staging Slowdown

### Chat Messages

| Character | Message |
|-----------|---------|
| dave 🔧 | Staging deploy is done. Everything looks good except... the /checkout endpoint is responding 40% slower than usual. |
| lisa 👑 | 40% slower? Is that within acceptable range? |

### Reminder
> Staging shows a 40% performance regression on a critical endpoint.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "40% is outside our SLA. We need to investigate before going to production." | "Staging has weaker hardware. Let's check the code diff — if nothing touches that path, it's the environment." |
| Quality | +10 | +5 |
| Dev Trust | +5 | +10 |
| PM (King) | -15 | +5 |
| Deadline | -10 | -5 |

### QA Insight
> **LEFT:** Performance regressions compound under production load. 40% slower in staging could mean 200% slower with real traffic.
>
> **RIGHT:** Comparing environments is smart. Just make sure your staging environment actually represents production conditions.

---

## Round 4: The Error Spike

### Chat Messages

| Character | Message |
|-----------|---------|
| dave 🔧 | Production deploy started. Monitoring dashboards up. Error rate is... 0.3%, slightly above our baseline of 0.1%. |
| raj 💻 | That could just be noise. New code paths always show a slight bump initially. |

### Reminder
> Error rate is 3x the baseline right after deploy.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "0.3% is 3x our baseline. Pause the rollout and investigate the errors." | "Give it 10 minutes to stabilize. Monitor closely. If it doesn't drop, we rollback." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +5 |
| PM (King) | -15 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** A 3x error increase is significant even if the absolute number seems small. At scale, 0.3% means thousands of failed transactions.
>
> **RIGHT:** Giving deploys time to stabilize is reasonable. Set a hard deadline for when you'll pull the trigger on rollback.

---

## Round 5: The Twitter Report

### Chat Messages

| Character | Message |
|-----------|---------|
| lisa 👑 | It's been 15 minutes. Error rate settled at 0.2%. But one customer just reported a payment failure on Twitter. |
| dave 🔧 | I can rollback in 5 minutes. But we'd lose the whole deploy and Monday's deadline. |

### Reminder
> A customer reported a failure publicly. Rollback or investigate?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "One customer report means more are silently failing. Roll back now." | "0.2% is near baseline. The Twitter report could be unrelated. Let's check the logs first." |
| Quality | +15 | -10 |
| Dev Trust | -5 | +10 |
| PM (King) | -15 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** For every customer who reports a problem, there are 10-100 who silently leave. Social media reports are the tip of the iceberg.
>
> **RIGHT:** Correlating reports with actual errors is the right instinct. Just don't let investigation become an excuse to avoid action.

---

## Round 6: The Weekend Gamble

### Chat Messages

| Character | Message |
|-----------|---------|
| lisa 👑 | It's 5:30 PM Friday. Deploy is live. Error rate is 0.15% — almost baseline. But Raj's edge cases haven't been fully tested. |
| dave 🔧 | I can set up PagerDuty alerts. If anything spikes overnight, I'll roll back from home. |
| raj 💻 | I'm honestly not comfortable leaving untested edge cases in production over the weekend. |

### Reminder
> 5:30 PM Friday. Leave untested code live over the weekend, or roll back?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Roll back. We'll test the edge cases Monday and redeploy with confidence." | "Set up the alerts. Edge cases are low-probability. If monitoring is clean, we're fine." |
| Quality | +15 | -10 |
| Dev Trust | -5 | +10 |
| PM (King) | -20 | +15 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Rolling back a "working" deploy takes courage. But leaving untested code in production over a weekend is how 3 AM incidents happen.
>
> **RIGHT:** Monitoring and alerting is a valid safety net — if someone actually responds. Make sure the on-call engineer knows what to watch for.

---

## Endings

### Chaos Resolved (all meters survived)

> The deploy survived Friday and the weekend. Monday morning, the payment integration went live without a hitch. Dave's monitoring caught a minor blip Saturday night, but it resolved itself. Lisa told the VP, "We shipped on time because the team balanced speed with caution." Raj slept well. The QA Knight earned the team's trust — not by blocking the deploy, but by knowing when to push and when to bend.

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | The deploy went out with no testing, no monitoring, and no plan. Saturday at 2 AM, payments started failing silently. By Monday, $47K in transactions had been lost. Lisa's email subject line: "Who approved this deploy?" Your name was the only one on the sign-off sheet. |
| Quality | 100% | You demanded full regression, load testing, security audit, and a two-week burn-in period — for a CSS fix and a timezone edge case. The team missed the Monday deadline, the enterprise clients threatened to cancel, and Lisa told HR, "QA doesn't understand business timelines." |
| Dev Trust | 0% | You questioned every line of Raj's code, re-ran Dave's pipeline three times, and demanded manual verification of every automated test. Dave said, "I've never seen someone trust a CI pipeline less than you." Raj started committing to a branch you couldn't see. |
| Dev Trust | 100% | "Pipeline is green? Ship it. Raj tested manually? Good enough." You rubber-stamped every decision. When the payment bug hit production, the postmortem asked: "What did QA actually verify?" Nobody had a good answer. |
| PM (King) | 0% | Lisa's Monday morning message to leadership: "QA blocked our deploy, missed our client commitment, and has no plan for when we CAN deploy." Your manager scheduled a "career alignment" meeting. You know what that means. |
| PM (King) | 100% | You said yes to the Friday deploy, yes to skipping tests, yes to ignoring the staging slowdown. When the payment system crashed Sunday, Lisa told the CEO, "QA validated everything." You validated nothing. |
| Deadline | 0% | The deploy window closed. Then re-opened. Then closed again. Three weeks of "almost ready" later, the enterprise clients signed with a competitor. The project was shelved. "We had the feature built," Lisa said. "We just couldn't ship it." |
| Deadline | 100% | You pushed the team to deploy so fast that nobody verified the database migration script. The deploy went out in 8 minutes flat — a new record. It also corrupted 12,000 customer payment records. The rollback took 6 hours. |

---

## Balance Verification

### All LEFT (cautious) → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 55 | 40 | 45 |
| R2 | 70 | 45 | 30 | 30 |
| R3 | 80 | 50 | 15 | 20 |
| R4 | 90 | 45 | **0** ☠️ | 10 |

**Result:** FIRED at Round 4. PM hits 0%. Quality approaches 100%.

### All RIGHT (ship it) → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 45 | 60 | 60 | 55 |
| R2 | 40 | 70 | 65 | 65 |
| R3 | 45 | 80 | 70 | 60 |
| R4 | 40 | 85 | 80 | 65 |
| R5 | 30 | 95 | 90 | 70 |
| R6 | 20 | **100+** ☠️ | **100+** ☠️ | 80 |

**Result:** FIRED at Round 6. DevTrust AND PM both hit 100%.

### Winning Path: R, R, L, R, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 45 | 60 | 60 | 55 |
| R2 | 40 | 70 | 65 | 65 |
| R3 | 50 | 75 | 50 | 55 |
| R4 | 45 | 80 | 60 | 60 |
| R5 | 60 | 75 | 45 | 50 |
| R6 | 50 | 85 | 60 | 60 |

**Result:** SURVIVED! DevTrust at 85 is high but safe. Good balance.

### Winning Path: L, R, R, R, L, L
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 55 | 40 | 45 |
| R2 | 50 | 65 | 45 | 55 |
| R3 | 55 | 75 | 50 | 50 |
| R4 | 50 | 80 | 60 | 55 |
| R5 | 65 | 75 | 45 | 45 |
| R6 | 80 | 70 | 25 | 35 |

**Result:** SURVIVED but tight! PM at 25 and Deadline at 35 are both low. Quality at 80 is high.
