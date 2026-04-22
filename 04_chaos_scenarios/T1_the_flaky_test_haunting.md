# T1: "The Flaky Test Haunting"

**Category:** Technical Chaos
**Difficulty:** 3 (Medium)
**Chat Channel:** #ci-cd-pipeline
**Tags:** flaky-tests, test-automation, ci-cd

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| max | Max | SDET / Automation Engineer | 🤖 |
| yuki | Yuki | Release Manager | 🚀 |
| omar | Omar | Platform Engineer | ⚙️ |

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

> The CI pipeline has failed 4 times today. Different tests each time. The team is frustrated — nobody trusts the test suite anymore. Max wrote most of the tests and insists they're fine. Yuki needs a green build for tomorrow's release. Omar says the infrastructure might be the problem. Everyone has a theory. Nobody has proof. Fix the pipeline before the team abandons testing altogether.

---

## Round 1: The Pipeline is Red

### Chat Messages

| Character | Message |
|-----------|---------|
| yuki 🚀 | CI failed again. This is the 4th time today. Different test each time. I can't cut a release with a red pipeline. |
| max 🤖 | These tests pass locally every time. It's an infrastructure issue — containers are running out of memory or something. |
| omar ⚙️ | Container memory is fine. I checked. Maybe the tests have timing dependencies? |

### Reminder
> Pipeline keeps failing with different tests. Everyone is blaming each other.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Let's look at the data. Can we pull the last 50 pipeline runs and see which tests fail most frequently?" | "Max, can you add retry logic to the flaky tests? That'll unblock the release while we investigate root cause." |
| Quality | +10 | -10 |
| Dev Trust | +5 | +10 |
| PM (King) | -5 | +10 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Data-driven debugging identifies the actual problem. Gut feelings about "infra" vs "tests" just create blame cycles.
>
> **RIGHT:** Retry logic is a band-aid, not a cure. It hides problems and makes the suite slower. But it does unblock releases today.

---

## Round 2: The Data Reveals

### Chat Messages

| Character | Message |
|-----------|---------|
| max 🤖 | I pulled the data. 8 tests fail intermittently. 3 of them use the same database setup. 2 rely on external API calls. The other 3... I'm not sure. |
| yuki 🚀 | So we have 8 ticking time bombs in our pipeline. How long to fix all of them? |
| omar ⚙️ | The database ones might be connection pool exhaustion. I've seen that before. |

### Reminder
> 8 flaky tests identified. Multiple root causes suspected.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Let's quarantine all 8 flaky tests into a separate suite. Run them nightly, not on every PR. That gives us a reliable PR pipeline." | "Fix the 3 database tests first — they have a clear hypothesis. Mock the external API calls. That fixes 5 of 8." |
| Quality | +5 | +10 |
| Dev Trust | -5 | +5 |
| PM (King) | +10 | -10 |
| Deadline | +10 | -10 |

### QA Insight
> **LEFT:** Quarantining flaky tests restores pipeline trust immediately. But quarantined tests have a tendency to be forgotten forever.
>
> **RIGHT:** Fixing root causes is the right long-term play. But it takes time — and the release train doesn't wait.

---

## Round 3: The Coverage Debate

### Chat Messages

| Character | Message |
|-----------|---------|
| yuki 🚀 | If we quarantine those tests, what's our actual test coverage? Are we still safe to release? |
| max 🤖 | Those 8 tests cover payment processing and user authentication. Removing them drops critical path coverage from 85% to 67%. |
| omar ⚙️ | 67% on critical paths is... not great. |

### Reminder
> Quarantining flaky tests would drop critical path coverage to 67%.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "67% is too low for payment and auth. We need to write simpler replacement tests for those paths before we quarantine." | "67% plus manual smoke testing before each release covers us. I'll add the manual checks to the release checklist." |
| Quality | +15 | -5 |
| Dev Trust | -5 | +5 |
| PM (King) | -15 | +10 |
| Deadline | -15 | +5 |

### QA Insight
> **LEFT:** Maintaining coverage is crucial, but writing new tests while the pipeline is broken is doing two jobs at once. Prioritize wisely.
>
> **RIGHT:** Manual testing fills gaps, but it doesn't scale and it introduces human error. It's a bridge, not a destination.

---

## Round 4: The Pressure Builds

### Chat Messages

| Character | Message |
|-----------|---------|
| yuki 🚀 | Release is blocked. Marketing has the launch email drafted. The App Store listing is updated. We NEED a green build by tomorrow. |
| max 🤖 | I can force-merge by skipping the pipeline check. We've done it before for hotfixes. |
| omar ⚙️ | If we skip the pipeline, we're basically deploying with no automated testing. That's a big risk. |

### Reminder
> Release is blocked. Someone suggests skipping CI entirely.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "No pipeline skip. If we deploy without testing, we're gambling with production. Let me run a focused test suite on the release branch manually." | "We can skip the flaky tests only — not the entire pipeline. Mark them as allowed-to-fail and ship what's green." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +10 |
| PM (King) | -10 | +5 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Refusing to skip CI shows backbone. But "I'll test manually" is a promise — make sure you can actually deliver in time.
>
> **RIGHT:** Allowed-to-fail is a pragmatic middle ground. But it normalizes ignoring test failures, which is a slippery slope.

---

## Round 5: The Root Cause

### Chat Messages

| Character | Message |
|-----------|---------|
| omar ⚙️ | Found something. The CI runners were recently updated to a new Docker image. The database client version changed. That's why the DB tests are flaky — connection timeout defaults are different. |
| max 🤖 | So it IS an infra issue! I knew the tests were fine! |
| yuki 🚀 | Can we just roll back the Docker image? |

### Reminder
> Root cause found. Infrastructure change caused the flakiness. Quick fix or proper fix?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Roll back the Docker image for now. Then we properly update the tests to handle the new connection settings." | "Update the test configurations to match the new Docker image. Rolling back infra is a temporary band-aid." |
| Quality | -5 | +15 |
| Dev Trust | +10 | -10 |
| PM (King) | +15 | -10 |
| Deadline | +10 | -15 |

### QA Insight
> **LEFT:** Rolling back infra is fast and safe. But you'll face the same issue next time the Docker image updates. Schedule the config update.
>
> **RIGHT:** Updating configs fixes the root cause but risks introducing new issues right before release. Timing matters.

---

## Round 6: The Process Fix

### Chat Messages

| Character | Message |
|-----------|---------|
| yuki 🚀 | Pipeline is green! We can release. But I never want to go through this again. How do we prevent this? |
| max 🤖 | We should pin Docker image versions in CI and only update them intentionally, not automatically. |
| omar ⚙️ | Pinning works but means we fall behind on security patches. What if we add a staging CI step that runs on new images first? |

### Reminder
> Pipeline is fixed. Now decide: prevent this from happening again or move on?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Omar's staging CI idea is solid. Let's add a weekly pipeline that runs tests against the latest images. Breakage shows up before it blocks releases." | "Pin the versions for now and ship. We can discuss the staging CI idea in the next sprint retro. Release first." |
| Quality | +10 | -5 |
| Dev Trust | +5 | +5 |
| PM (King) | -10 | +15 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Proactive infrastructure testing prevents future crises. The best time to build it is right after you've felt the pain.
>
> **RIGHT:** Shipping first is pragmatic. But "we'll discuss it next sprint" often means "we'll discuss it never." Create the ticket NOW.

---

## Endings

### Chaos Resolved (all meters survived)

> The pipeline is green, the release shipped on time, and the team has a plan to prevent flaky test crises. Max and Omar stopped blaming each other and started a shared "CI Health" dashboard. Yuki added a new release checklist item: "Verify CI runner versions haven't changed." You proved that QA isn't just about finding bugs — it's about keeping the whole delivery pipeline healthy.

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You added retry logic, skipped failing tests, and let the pipeline pass with 67% coverage. The release went out and crashed on payment processing — the exact flow covered by the quarantined tests. "We literally had tests for this," Max said. "We just... turned them off." |
| Quality | 100% | You refused to release until all 8 tests were fixed, coverage was back to 85%, and a staging CI pipeline was built and validated. That took 3 weeks. The marketing launch email was sent three times with new dates. Yuki's status report: "QA standards are blocking all releases." |
| Dev Trust | 0% | You blamed Max for writing bad tests, questioned Omar's infrastructure, and rejected every proposed solution. Max stopped maintaining the test suite — "If QA doesn't trust my tests, why should I write them?" The pipeline went from 8 flaky tests to 40. |
| Dev Trust | 100% | "Max says the tests are fine? Must be infra. Omar says it's the Docker image? Just roll back." You accepted every explanation without digging deeper. The team developed a habit of hand-waving test failures. Six months later, nobody trusted or maintained the test suite at all. |
| PM (King) | 0% | You insisted on writing replacement tests, building staging CI, and refusing any shortcuts. The release slipped by 2 weeks. Yuki escalated: "QA is treating a pipeline issue like a 6-month infrastructure project." Your manager agreed. |
| PM (King) | 100% | "Skip the pipeline? Sure. Force-merge? Why not. Retry until green? Absolutely." You removed every guardrail Yuki asked you to remove. When the next release had a critical bug, the postmortem found: "Pipeline was green because all failing tests were marked as allowed-to-fail." |
| Deadline | 0% | "Let me investigate one more thing" became your catchphrase. The release window closed, then the next one, then the quarterly window. Marketing pulled the campaign. Yuki's calendar invite for the postmortem was titled: "Why we can't ship software." |
| Deadline | 100% | You force-merged everything, skipped all tests, and shipped in 2 hours. The app crashed on launch for 15% of users — a regression that any of the 8 "flaky" tests would have caught. The 1-star reviews started pouring in within minutes. |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 55 | 45 | 40 |
| R2 | 65 | 50 | 55 | 50 |
| R3 | 80 | 45 | 40 | 35 |
| R4 | 90 | 40 | 30 | 25 |
| R5 | 85 | 50 | 45 | 35 |
| R6 | 95 | 55 | 35 | 25 |

**Result:** SURVIVED but Quality at 95 is one step from death. Very tight.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 40 | 60 | 60 | 60 |
| R2 | 50 | 65 | 50 | 50 |
| R3 | 45 | 70 | 60 | 55 |
| R4 | 40 | 80 | 65 | 65 |
| R5 | 55 | 70 | 55 | 50 |
| R6 | 50 | 75 | 70 | 60 |

**Result:** SURVIVED! All-right works but Quality is low at 40. Playable difficulty 3 scenario.

### Winning Path: L, R, R, L, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 55 | 45 | 40 |
| R2 | 70 | 60 | 35 | 30 |
| R3 | 65 | 65 | 45 | 35 |
| R4 | 75 | 60 | 35 | 25 |
| R5 | 70 | 70 | 50 | 35 |
| R6 | 65 | 75 | 65 | 45 |

**Result:** SURVIVED with good balance. Deadline was tight in the middle.
