# T2: "API Breaking Change"

**Category:** Technical Chaos
**Difficulty:** 4 (Medium-Hard)
**Chat Channel:** #api-integrations
**Tags:** api-testing, versioning, third-party-dependencies

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| felix | Felix | API Developer | 🔌 |
| diana | Diana | Mobile Team Lead | 📱 |
| sam | Sam | CTO | 🏛️ |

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

> You got an email from a third-party payment provider: "API v2 will be deprecated in 14 days." Your app still uses v2. The new v3 has breaking changes — different response formats, new required fields, and removed endpoints. Felix says migration is easy. Diana says the mobile apps need at least a week. Sam wants zero downtime. You have 14 days and zero margin for error.

---

## Round 1: The Deprecation Notice

### Chat Messages

| Character | Message |
|-----------|---------|
| felix 🔌 | I read through the v3 docs. Most endpoints are similar — just different field names. I can update the backend in 2-3 days. |
| diana 📱 | The mobile apps parse API responses directly. Any field name change means we need a new app release through the stores. That's 5-7 days for Apple review alone. |
| sam 🏛️ | We cannot have payment downtime. What's the plan? |

### Reminder
> 14-day deadline. Backend says 3 days, mobile says 7 days for store review.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need a compatibility layer on the backend that translates v3 responses to the old format. Mobile apps don't need to change immediately." | "Let's update everything at once — backend and mobile. Start both now, target day 10, leave 4 days of buffer for testing." |
| Quality | +5 | +10 |
| Dev Trust | +10 | -5 |
| PM (King) | +5 | -5 |
| Deadline | +10 | -10 |

### QA Insight
> **LEFT:** A compatibility layer is smart — it decouples backend migration from mobile releases. But it's extra code that needs its own testing.
>
> **RIGHT:** Parallel work is fast but risky. If either track slips, there's no buffer. And coordinating a synchronized release is complex.

---

## Round 2: The Hidden Breaking Change

### Chat Messages

| Character | Message |
|-----------|---------|
| felix 🔌 | Bad news. The v3 pagination is completely different. v2 uses offset/limit, v3 uses cursor-based. Our transaction history page relies heavily on offset pagination. |
| diana 📱 | That means the mobile transaction history screen needs a full rewrite. Not just field mapping — actual logic changes. |

### Reminder
> A major breaking change was discovered. Transaction history needs a full rewrite.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We should build the cursor pagination adapter in the backend too. Mobile gets the old format, backend handles the translation." | "Transaction history can use v2 until it's deprecated. Let's focus on checkout — that's the revenue-critical path." |
| Quality | +10 | -5 |
| Dev Trust | +5 | +5 |
| PM (King) | -10 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Backend adapters are elegant but double the API surface you need to test. Every translation layer is a potential bug factory.
>
> **RIGHT:** Prioritizing by business impact is smart. But remember — v2 IS getting deprecated. You're just moving the deadline, not removing it.

---

## Round 3: The Testing Strategy

### Chat Messages

| Character | Message |
|-----------|---------|
| sam 🏛️ | What's the test plan? I need to know we won't break payments during migration. |
| felix 🔌 | I can set up a shadow mode — send requests to both v2 and v3, compare responses. Any mismatches, we alert. |
| diana 📱 | That's great for the backend. But who's testing the mobile flows end-to-end? |

### Reminder
> CTO wants a test plan. Shadow mode proposed for backend comparison.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Shadow mode for backend, plus I'll build an end-to-end test suite that covers every payment flow on both v2 and v3 simultaneously." | "Shadow mode is enough for backend. For mobile, I'll do manual testing of the critical payment flows on both iOS and Android." |
| Quality | +15 | -5 |
| Dev Trust | -5 | +10 |
| PM (King) | -5 | +5 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Parallel test suites give you high confidence but take time to build. If you're building tests while the migration is happening, you're racing two clocks.
>
> **RIGHT:** Manual testing is faster to start but doesn't scale. With 14 days of pressure, you'll likely only test happy paths.

---

## Round 4: The Sandbox Problem

### Chat Messages

| Character | Message |
|-----------|---------|
| felix 🔌 | The payment provider's v3 sandbox is broken. Their test endpoints return 500 errors for half the calls. I filed a support ticket but they say 48-hour response time. |
| diana 📱 | We can't test payments against a broken sandbox. What do we do? |
| sam 🏛️ | We have 9 days left. We can't wait 48 hours for a vendor to fix their sandbox. |

### Reminder
> Third-party sandbox is broken. Can't test payment flows. Vendor is slow.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "I'll build a mock server that simulates v3 responses based on the API docs. It won't catch vendor-side bugs but it tests our integration logic." | "Let's test what we can against the working sandbox endpoints. For the broken ones, we'll validate in production with a small percentage of traffic." |
| Quality | +5 | -10 |
| Dev Trust | +10 | -5 |
| PM (King) | -5 | +10 |
| Deadline | -5 | +5 |

### QA Insight
> **LEFT:** Mock servers test YOUR code, not the vendor's API. They're excellent for integration logic but can create false confidence about the actual API behavior.
>
> **RIGHT:** Testing in production with real traffic is honest but risky. If the 500 errors happen with real customers, you've lost real money.

---

## Round 5: The Rollback Plan

### Chat Messages

| Character | Message |
|-----------|---------|
| sam 🏛️ | We're deploying in 3 days. What's the rollback plan if v3 fails? |
| felix 🔌 | I can add a feature flag to switch between v2 and v3. If v3 fails, flip the flag and we're back on v2 instantly. |
| diana 📱 | The mobile apps can't feature-flag at runtime. If the mobile release goes out with v3, rolling back means submitting another app update. |

### Reminder
> Rollback is easy for backend (feature flag) but hard for mobile (needs store re-submission).

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Deploy backend v3 behind the feature flag first. Test in production for 48 hours. Only then submit the mobile update." | "Ship everything together. The feature flag covers backend. For mobile, we keep v2 code in the app and switch via remote config." |
| Quality | +10 | +5 |
| Dev Trust | +5 | +10 |
| PM (King) | -15 | +5 |
| Deadline | -10 | -5 |

### QA Insight
> **LEFT:** Staged rollouts reduce blast radius. But 48 hours of backend testing eats into your 14-day deadline. Plan accordingly.
>
> **RIGHT:** Remote config for mobile is clever — it gives you a server-side kill switch. But test BOTH code paths, not just the happy path.

---

## Round 6: The Migration Day

### Chat Messages

| Character | Message |
|-----------|---------|
| felix 🔌 | Feature flag is ON. v3 is handling 10% of production traffic. Error rate is 0.5% — all from one specific endpoint: refunds. |
| diana 📱 | Refunds! That's the worst endpoint to break. Customers who need refunds are already upset. |
| sam 🏛️ | Do we roll back everything, or fix the refund endpoint and keep going? |

### Reminder
> v3 is live for 10% of traffic. Refund endpoint is failing. Fix forward or roll back?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Roll back to v2 for now. We have 3 days until deprecation. Fix the refund endpoint, retest, and redeploy." | "Disable the refund endpoint on v3 only. Route refund requests through v2 while Felix fixes it. Everything else stays on v3." |
| Quality | +10 | +5 |
| Dev Trust | -10 | +10 |
| PM (King) | -15 | +10 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Full rollback is the safest option for customers. But 3 days to fix, retest, and redeploy is extremely tight with a hard deprecation deadline.
>
> **RIGHT:** Partial routing is creative — it keeps the migration momentum while isolating the broken endpoint. But mixed v2/v3 traffic is complex to monitor.

---

## Endings

### Chaos Resolved (all meters survived)

> The API migration completed with 2 days to spare. The refund endpoint bug was a missing field mapping that Felix fixed in an hour. The feature flag let you gradually increase traffic from 10% to 100% with confidence. Sam told the board, "We migrated our entire payment infrastructure with zero customer-facing downtime." The compatibility layer you built saved the mobile team a week of panic. Diana sent you a PR review comment: "This adapter test suite is beautiful."

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You skipped the shadow mode, skipped the mock server, and tested against the broken sandbox. The migration went live and 8% of payments failed silently. By the time anyone noticed, $23K in transactions were lost. |
| Quality | 100% | You built a mock server, a shadow pipeline, an end-to-end suite, a load test, and insisted on 7 days of parallel running. The 14-day deadline passed. v2 was deprecated. Payments stopped completely. "We had the most thorough test plan," you said, to an empty office. |
| Dev Trust | 0% | You rejected Felix's feature flag as "too risky," rewrote Diana's mobile API client yourself, and insisted on reviewing every line of migration code. Felix stopped contributing: "If QA is going to rewrite everything, why do you need developers?" |
| Dev Trust | 100% | "Felix says 2 days? Sounds right." You accepted every estimate, every shortcut, every "it should work." The migration deployed with 12 untested edge cases. 4 of them failed in production. |
| PM (King) | 0% | You insisted on a 48-hour production burn-in, a full rollback drill, and zero-downtime migration — all within 14 days. Sam said, "QA's requirements are more complex than the actual migration." The board lost confidence in the engineering team. |
| PM (King) | 100% | You agreed to ship without testing the sandbox, without a rollback plan, and without staged rollout. Sam was happy — until the refund endpoint crashed and 200 angry customers called support in one hour. "Who approved this migration?" |
| Deadline | 0% | The compatibility layer took 5 days. The test suite took 4 days. The staged rollout took 3 days. Day 14 arrived and you were "almost ready." v2 was deprecated. Payments went down for 6 hours until Felix emergency-deployed a half-tested v3. |
| Deadline | 100% | You pushed for same-day migration — skip the shadow mode, skip the staged rollout, flip the switch. The migration completed in 3 hours. The refund bug took down payments for 2 hours. The rollback took another hour. Net result: 3 hours of downtime on what was supposed to be a zero-downtime migration. |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 55 | 60 |
| R2 | 65 | 65 | 45 | 50 |
| R3 | 80 | 60 | 40 | 35 |
| R4 | 85 | 70 | 35 | 30 |
| R5 | 95 | 75 | 20 | 20 |
| R6 | **100+** ☠️ | 65 | 5 | 10 |

**Result:** FIRED at Round 6. Quality hits 100%. PM and Deadline both dangerously low.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 45 | 40 |
| R2 | 55 | 50 | 55 | 45 |
| R3 | 50 | 60 | 60 | 55 |
| R4 | 40 | 55 | 70 | 60 |
| R5 | 45 | 65 | 75 | 55 |
| R6 | 50 | 75 | 85 | 60 |

**Result:** SURVIVED! But Quality dipped to 40 and PM at 85 is high. Tight game.

### Winning Path: L, R, R, L, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 55 | 60 |
| R2 | 50 | 65 | 65 | 65 |
| R3 | 45 | 75 | 70 | 75 |
| R4 | 50 | 85 | 65 | 70 |
| R5 | 60 | 90 | 50 | 60 |
| R6 | 65 | **100** ☠️ | 60 | 65 |

**Result:** FIRED at Round 6! DevTrust hits exactly 100.

### Winning Path: R, L, R, L, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 45 | 40 |
| R2 | 70 | 50 | 35 | 30 |
| R3 | 65 | 60 | 40 | 40 |
| R4 | 70 | 70 | 35 | 35 |
| R5 | 80 | 75 | 20 | 25 |
| R6 | 85 | 85 | 30 | 30 |

**Result:** SURVIVED! Quality high at 85, PM low at 20 mid-game but recovered. Exciting playthrough.

### Winning Path: R, R, R, L, R, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 45 | 40 |
| R2 | 55 | 50 | 55 | 45 |
| R3 | 50 | 60 | 60 | 55 |
| R4 | 55 | 70 | 55 | 50 |
| R5 | 60 | 80 | 60 | 45 |
| R6 | 65 | 90 | 70 | 50 |

**Result:** SURVIVED! DevTrust at 90 is high but safe. Clean balanced finish.
