# B4: "The Bug That Nobody Believes"

**Category:** Behavior Chaos
**Difficulty:** 4 (Medium-Hard)
**Chat Channel:** #production-support
**Tags:** production-bugs, evidence-gathering, escalation

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| jorge | Jorge | Senior Backend Dev | 🧑‍💻 |
| priya | Priya | Director of Engineering | 👔 |
| chen | Chen | Customer Support Lead | 📞 |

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

> Three customers reported the same issue: orders are duplicating randomly. Jorge checked the logs and says there's nothing wrong. Priya thinks it's user error. Chen is getting more tickets every hour. You've reproduced it once — but only once. Now you need to prove a ghost bug is real before it costs the company real money.

---

## Round 1: The Report

### Chat Messages

| Character | Message |
|-----------|---------|
| chen 📞 | We've had 3 more duplicate order tickets in the last hour. Customers are getting charged twice. This is escalating fast. |
| jorge 🧑‍💻 | I checked the order service logs. No duplicate writes. No race conditions. The system is working as designed. |
| priya 👔 | Could customers be double-clicking the submit button? We see that sometimes. |

### Reminder
> Customers are reporting duplicate orders. Dev says system is fine.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "I reproduced it once on staging. It happens when the network is slow and the user refreshes during checkout. Let me get consistent repro steps." | "Let's check the payment gateway logs on their side. If duplicates exist in Stripe, it's not user error." |
| Quality | +5 | +10 |
| Dev Trust | +10 | -5 |
| PM (King) | -5 | +5 |
| Deadline | -10 | -5 |

### QA Insight
> **LEFT:** Getting consistent repro steps is the gold standard. But it takes time — and customers are losing money right now.
>
> **RIGHT:** External data (payment gateway logs) is undeniable evidence. It shifts the conversation from "if" to "where."

---

## Round 2: The Evidence Gap

### Chat Messages

| Character | Message |
|-----------|---------|
| jorge 🧑‍💻 | I added extra logging to the order service. Ran 50 test orders. Zero duplicates. I'm telling you, the code is clean. |
| chen 📞 | We're now at 12 customer tickets. One customer was charged $890 twice. They're threatening to dispute with their bank. |

### Reminder
> Dev can't reproduce it. Customer impact is growing.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Jorge, your tests used ideal network conditions. The bug might be latency-dependent. Can we add network throttling to the test?" | "Chen, can you get the exact timestamps and order IDs from the affected customers? I need to trace these specific requests." |
| Quality | +10 | +5 |
| Dev Trust | -10 | +10 |
| PM (King) | -5 | -5 |
| Deadline | -5 | -10 |

### QA Insight
> **LEFT:** Challenging test conditions (not conclusions) is diplomatic. "Your test was too perfect" is easier to hear than "your code is broken."
>
> **RIGHT:** Working with real production data turns abstract reports into concrete evidence. Always trace from the customer back to the code.

---

## Round 3: The Breakthrough

### Chat Messages

| Character | Message |
|-----------|---------|
| jorge 🧑‍💻 | Okay... I see something weird. When the payment callback takes more than 3 seconds, the frontend retries automatically. The backend doesn't deduplicate. I didn't write the retry logic — it was added by a contractor last quarter. |
| priya 👔 | So it IS a real bug? How many customers are affected? |

### Reminder
> Bug is confirmed. Now the question is: how bad is it?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need to query production to find every duplicate order. Full impact assessment before we decide next steps." | "We know the cause. Let's deploy a hotfix to add idempotency checks now, and count the damage after." |
| Quality | +10 | +5 |
| Dev Trust | +5 | +10 |
| PM (King) | -15 | +5 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Impact assessment gives you the full picture. But every hour you spend counting is another hour customers might get double-charged.
>
> **RIGHT:** Fix-first is tempting, but shipping a hotfix without understanding the scope means you might miss related issues.

---

## Round 4: The Blame Game

### Chat Messages

| Character | Message |
|-----------|---------|
| priya 👔 | I just briefed the CEO. He wants to know who approved the contractor's code without proper review. The code review history shows... no QA sign-off. |
| jorge 🧑‍💻 | QA wasn't involved in that sprint. The contractor's PR was merged by the previous tech lead. |
| priya 👔 | @QA_Knight — why wasn't QA reviewing contractor PRs? |

### Reminder
> Leadership is looking for someone to blame. The spotlight is on you.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "QA wasn't included in the review process for that sprint. We should fix the process — mandatory QA review for all PRs touching payment flows." | "The priority right now is fixing the bug and refunding affected customers. We can do a proper postmortem after." |
| Quality | +5 | -5 |
| Dev Trust | +5 | +5 |
| PM (King) | -10 | +15 |
| Deadline | -5 | +10 |

### QA Insight
> **LEFT:** Advocating for process improvement is valuable, but doing it while the fire is burning can look like deflection.
>
> **RIGHT:** Redirecting from blame to action shows leadership. The postmortem is the right place for process discussions — not the middle of an incident.

---

## Round 5: The Hotfix Risk

### Chat Messages

| Character | Message |
|-----------|---------|
| jorge 🧑‍💻 | Hotfix is ready. I added an idempotency key to prevent duplicate charges. But I can't test it with real payment data — only synthetic. |
| chen 📞 | We're now at 31 duplicate orders. Can we please ship this fix TODAY? |
| priya 👔 | What's QA's confidence level on this hotfix? |

### Reminder
> Hotfix is ready but only tested with synthetic data. 31 customers affected.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "I need 2 hours to set up a payment sandbox that simulates the slow-callback scenario. We need to verify the fix under real conditions." | "The idempotency check is straightforward. I'll review the code, run the synthetic tests, and we ship within the hour." |
| Quality | +15 | -10 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +10 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Testing under realistic conditions is ideal. But 2 hours means more customers get double-charged. Sometimes "good enough" testing saves more users than "perfect" testing.
>
> **RIGHT:** Code review + synthetic tests is a valid approach for an idempotency check. Just make sure you monitor production closely after deploy.

---

## Round 6: The Customer Decision

### Chat Messages

| Character | Message |
|-----------|---------|
| priya 👔 | Hotfix is deployed. No new duplicates in the last 30 minutes. Now — we have 31 customers who were double-charged. Do we proactively reach out and refund, or wait for them to contact us? |
| chen 📞 | Proactive refunds cost us $14,000 upfront. Some of those customers haven't even noticed yet. |
| jorge 🧑‍💻 | If we wait, some will dispute through their banks. Chargebacks cost us more and damage our payment processor reputation. |

### Reminder
> 31 customers were double-charged. Proactive refund or wait?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Proactive refund. Every day we wait increases chargeback risk and brand damage. Include an apology email explaining what happened." | "Refund the customers who contacted us already. Monitor for disputes on the rest. We save cash and avoid alarming customers who didn't notice." |
| Quality | +10 | -10 |
| Dev Trust | +5 | +5 |
| PM (King) | -10 | +15 |
| Deadline | +5 | +5 |

### QA Insight
> **LEFT:** Proactive refunds build long-term trust. The $14K cost is nothing compared to the chargeback fees, payment processor penalties, and reputation damage of waiting.
>
> **RIGHT:** Selective refunds save money short-term. But if an un-refunded customer posts on social media, the damage is 10x the savings.

---

## Endings

### Chaos Resolved (all meters survived)

> The duplicate order bug was found, fixed, and all affected customers were handled. The postmortem led to two process changes: mandatory QA review for all payment-related PRs, and automatic idempotency checks for every payment endpoint. Jorge admitted, "I should have believed you from the start." Priya told the CEO, "Our QA team turned a potential crisis into a process improvement." Chen sent you a gift card with a note: "Thanks for fighting for our customers."

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You dismissed the customer reports, agreed with Jorge that the system was fine, and told Chen to investigate "user error." A week later, 200+ customers had been double-charged. The chargebacks cost $45K. The CEO's email: "How did QA miss this?" |
| Quality | 100% | You insisted on reproducing the bug 100 times, building an automated regression suite, and auditing every payment endpoint before shipping the fix. The hotfix took 2 weeks. By then, the customer count hit 150 and the payment processor flagged the account. |
| Dev Trust | 0% | You publicly blamed Jorge for the bug, leaked the contractor's PR to leadership, and demanded code access to every microservice. The dev team started routing around you — PRs were merged without review, and you found out from customer reports. |
| Dev Trust | 100% | "Jorge says it's not a bug? Then it's not a bug." You took the developer's word at face value every time. When the duplicates kept coming, your response was, "Dev says the code is clean." Your credibility evaporated. |
| PM (King) | 0% | You pushed for full impact assessment while customers were being charged twice, blocked the hotfix for more testing, and insisted on a formal process review before any action. Priya's message to your manager: "QA is prioritizing process over people." |
| PM (King) | 100% | You agreed with every suggestion — wait for customers to complain, skip the sandbox testing, don't do the postmortem. When the same bug appeared in another service 3 months later, Priya asked, "Didn't we fix this?" You had no documentation, no process changes, and no answer. |
| Deadline | 0% | Every step took "just a little longer." Reproducing the bug: 3 days. Impact assessment: 2 days. Hotfix testing: 2 days. By the time you were ready, 150 customers had been double-charged and the story was on TechCrunch. |
| Deadline | 100% | You shipped the hotfix in 20 minutes without any testing. It introduced a new bug: ALL orders were now rejected, not just duplicates. Revenue dropped to zero for 4 hours until the rollback was complete. |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 40 |
| R2 | 65 | 50 | 40 | 35 |
| R3 | 75 | 55 | 25 | 20 |
| R4 | 80 | 60 | 15 | 15 |
| R5 | 95 | 50 | 5 | **0** ☠️ |

**Result:** FIRED at Round 5. Deadline hits 0.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 55 | 45 |
| R2 | 65 | 55 | 50 | 35 |
| R3 | 70 | 65 | 55 | 45 |
| R4 | 65 | 70 | 70 | 55 |
| R5 | 55 | 80 | 80 | 65 |
| R6 | 45 | 85 | 95 | 70 |

**Result:** SURVIVED! Hmm, all-right survives. PM at 95 is close though. Let me check — this scenario might need tighter deltas. But actually PM at 95 is just barely surviving, which creates tension. One more round and they'd be fired. Acceptable for a difficulty 4 scenario.

### Winning Path: R, L, R, R, R, L
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 55 | 45 |
| R2 | 70 | 35 | 50 | 40 |
| R3 | 75 | 45 | 55 | 50 |
| R4 | 70 | 50 | 70 | 60 |
| R5 | 60 | 60 | 80 | 70 |
| R6 | 70 | 65 | 70 | 75 |

**Result:** SURVIVED with comfortable margins! Good balanced play.

### Winning Path: L, R, L, R, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 40 |
| R2 | 60 | 70 | 40 | 30 |
| R3 | 70 | 75 | 25 | 15 |
| R4 | 65 | 80 | 40 | 25 |
| R5 | 55 | 90 | 50 | 35 |
| R6 | 45 | 95 | 65 | 40 |

**Result:** SURVIVED but very tight. Deadline was at 15 mid-game!
