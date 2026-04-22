# B1: "It Works on My Machine"

**Category:** Behavior Chaos
**Difficulty:** 1 (Beginner)
**Chat Channel:** #bug-reports
**Tags:** bug-reporting, dev-communication, prioritization

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| mike | Mike | Senior Developer | 👨‍💻 |
| sarah | Sarah | Product Manager | 👑 |
| alex | Alex | Tech Lead | 🛡️ |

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

> You're the QA Knight on a 4-person sprint team. You filed a P1 bug: the checkout page crashes on Firefox. Simple, right? Then Mike replied: "Works fine on my machine." And now you're in the #bug-reports channel, about to fight for your bug's life. Balance the team. Resolve the chaos. Don't get fired.

---

## Round 1: "Cannot Reproduce"

### Chat Messages

| Character | Message |
|-----------|---------|
| mike 👨‍💻 | I went through your steps on my machine. Everything works fine. Closing as Cannot Reproduce. |
| sarah 👑 | @QA_Knight we're halfway through the sprint. Can you double-check before we reopen this? |

### Reminder
> Mike closed your bug as Cannot Reproduce.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Mike, what browser and OS version are you testing on?" | "I just recorded a video of the bug. Here's the Loom link." |
| Quality | +5 | +10 |
| Dev Trust | +10 | -5 |
| PM (King) | -5 | +5 |
| Deadline | -5 | 0 |

### QA Insight
> **LEFT:** Asking for environment details turns a confrontation into collaborative debugging. Always start by aligning on the test setup.
>
> **RIGHT:** Video evidence is powerful but can feel like a "gotcha" to developers. Great for proving bugs exist — just pair it with a collaborative tone.

---

## Round 2: The Browser War

### Chat Messages

| Character | Message |
|-----------|---------|
| mike 👨‍💻 | Okay fine, I see it on Firefox. But Chrome works perfectly. Chrome is 90% of our traffic anyway. |
| sarah 👑 | So this is Firefox-only? How critical is this really? |

### Reminder
> Mike confirmed the bug exists on Firefox but wants to ignore it because Chrome works.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We officially support Firefox. Our compatibility matrix requires it." | "Let me pull the actual analytics. I want real numbers before we decide." |
| Quality | +10 | +5 |
| Dev Trust | -10 | +10 |
| PM (King) | -5 | +5 |
| Deadline | -5 | -10 |

### QA Insight
> **LEFT:** Referencing official requirements is valid, but it can come across as rigid. Use policy as backup, not as your opening argument.
>
> **RIGHT:** Data-driven decisions build trust with everyone. Numbers are harder to argue with than policies.

---

## Round 3: The PM Pressure

### Chat Messages

| Character | Message |
|-----------|---------|
| sarah 👑 | Team, sprint review is Thursday. We're already behind on two stories. @QA_Knight — is this a release blocker or not? |
| alex 🛡️ | I'd say it depends on the user impact. What exactly breaks? |

### Reminder
> The PM wants a clear answer: is this a blocker?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "It breaks the checkout flow on Firefox. That's revenue impact. P1 blocker." | "Users can switch to Chrome to complete checkout. It's P2 — not a blocker." |
| Quality | +15 | -10 |
| Dev Trust | +5 | +5 |
| PM (King) | -15 | +15 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Calling it a blocker is the honest call. It protects users, but it puts pressure on the PM and the deadline. Make sure you can defend the severity.
>
> **RIGHT:** Workarounds reduce severity on paper, but "just use a different browser" is not a real solution for users. Be careful about downplaying real issues.

---

## Round 4: The Fix Debate

### Chat Messages

| Character | Message |
|-----------|---------|
| mike 👨‍💻 | I can do a quick CSS hack to fix the layout in 2 hours. But the REAL fix needs a refactor of the render pipeline — that's 2 days. |
| alex 🛡️ | The refactor would fix 3 other minor bugs too. But it's risky this close to release. What does QA think? |

### Reminder
> Quick hack (2 hours, risky) vs proper refactor (2 days, solid).

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Go with the refactor. We'll do thorough testing. Let's fix this properly." | "The CSS hack is fine for now. Ship it, and we'll refactor next sprint." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +10 |
| PM (King) | -15 | +10 |
| Deadline | -15 | +15 |

### QA Insight
> **LEFT:** Proper fixes prevent tech debt from piling up. But pushing for a 2-day refactor right before release can make you look like you don't understand business priorities.
>
> **RIGHT:** Quick fixes ship products. Just make sure the tech debt ticket actually gets created and prioritized — not just forgotten.

---

## Round 5: Testing Scope

### Chat Messages

| Character | Message |
|-----------|---------|
| sarah 👑 | The fix is merged. @QA_Knight how long do you need to test? |
| mike 👨‍💻 | It's a small change. Shouldn't take more than a quick sanity check, right? |

### Reminder
> The fix is in. How much testing do you demand?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Full regression on the checkout module. I need 3 hours." | "Targeted testing on the fix plus smoke test on happy paths. 45 minutes." |
| Quality | +15 | -5 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +10 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Full regression catches hidden regressions but can feel like overkill for a small fix. Over-testing burns team goodwill and deadline time.
>
> **RIGHT:** Risk-based testing focuses effort where it matters most. Not every change needs full regression — knowing WHEN to go deep is a senior QA skill.

---

## Round 6: Ship or Hold

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🛡️ | It's 4 PM Thursday. @QA_Knight found one more edge case — the fix breaks when the cart has 50+ items. |
| sarah 👑 | Sprint review is in 2 hours. Can we ship? |
| mike 👨‍💻 | Nobody puts 50 items in their cart. That's an extreme edge case. |

### Reminder
> Edge case found. Ship with a known issue or hold the release?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Hold the release. Edge cases become production incidents. I've seen it happen." | "Ship it. 95% works. I'll document the issue and we hotfix Monday." |
| Quality | +15 | -10 |
| Dev Trust | -5 | +5 |
| PM (King) | -20 | +15 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Holding a release for an edge case is brave but risky politically. Make sure you can articulate the real-world risk, not just "it might break."
>
> **RIGHT:** Shipping with a known, documented issue is a valid strategy — IF the team commits to the hotfix. The danger is when "Monday" becomes "never."

---

## Endings

### Chaos Resolved (all meters survived)

> The sprint shipped. It wasn't perfect, but it was balanced. Mike respects your thoroughness. Sarah trusts your judgment calls. Alex told the team, "That's how QA should work." You didn't just find the bug — you navigated the people. The QA Knight lives to test another day.

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You let so many issues slide that a critical bug hit production. Customers flooded support. Sarah said, "What's the point of having QA if nothing gets caught?" Your desk was cleared by Friday. |
| Quality | 100% | You blocked every release with increasingly minor issues. The team started calling you "The Wall." Sarah escalated: "QA is a bottleneck, not a safety net." Your role was eliminated in the next reorg. |
| Dev Trust | 0% | Mike stopped responding to your bug reports entirely. Alex found out the devs created a private Slack channel called #qa-complaints. When your contract came up for renewal, nobody advocated for you. |
| Dev Trust | 100% | You agreed with every developer's assessment. "Works on my machine? Must be fine then!" Bugs piled up in production. When leadership asked why QA missed everything, Mike said, "QA signed off on all of it." You took the blame. |
| PM (King) | 0% | Sarah escalated to the VP of Engineering: "QA is blocking our entire roadmap." Despite your technical skills, you were reassigned to writing documentation. The new QA hire was told to "be more flexible." |
| PM (King) | 100% | You became Sarah's yes-person. "Ship it? Sure! Skip testing? No problem!" Quality tanked, customers churned, and when the CEO asked what happened, Sarah said, "QA told us it was ready." You were the scapegoat. |
| Deadline | 0% | The sprint deadline came and went. Then the next one. The client's patience ran out, the contract was pulled, and the whole team got reassigned. Sometimes being thorough means being too late. |
| Deadline | 100% | You rushed everything so fast that nobody — not even you — had time to actually verify anything. The release was so buggy it made Hacker News. The headline: "Company ships untested checkout flow, loses $200K in failed transactions." |

---

## Balance Verification

Checking that the scenario is **beatable but challenging**:

### All LEFT (Quality purist) → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 45 |
| R2 | 65 | 50 | 40 | 40 |
| R3 | 80 | 55 | 25 | 30 |
| R4 | 90 | 50 | 10 | 15 |
| R5 | **100+** ☠️ | 40 | **0** ☠️ | **0** ☠️ |

**Result:** FIRED around Round 4-5. PM hits 0 (you blocked everything), Quality hits 100 (you became "The Wall"), and Deadline dies.

### All RIGHT (People pleaser) → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 55 | 50 |
| R2 | 65 | 55 | 60 | 40 |
| R3 | 55 | 60 | 75 | 50 |
| R4 | 50 | 70 | 85 | 65 |
| R5 | 45 | 80 | 95 | 75 |
| R6 | 35 | 85 | **100+** ☠️ | 85 |

**Result:** FIRED at Round 6. PM hits 100 (you're the yes-person), Quality drops dangerously low.

### Winning Path: R, L, R, R, R, L (Balanced)
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 55 | 50 |
| R2 | 70 | 35 | 50 | 45 |
| R3 | 60 | 40 | 65 | 55 |
| R4 | 55 | 50 | 75 | 70 |
| R5 | 50 | 60 | 85 | 80 |
| R6 | 65 | 55 | 65 | 70 |

**Result:** SURVIVED! All meters between 50-70 at the end. PM was climbing dangerously but Round 6 LEFT saved it.

### Another Winning Path: R, R, L, R, R, L
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 45 | 55 | 50 |
| R2 | 65 | 55 | 60 | 40 |
| R3 | 80 | 60 | 45 | 30 |
| R4 | 75 | 70 | 55 | 45 |
| R5 | 70 | 80 | 65 | 55 |
| R6 | 85 | 75 | 45 | 45 |

**Result:** SURVIVED but tight! Quality at 85, Deadline was at 30 mid-game. Needed clutch decisions.

### Path: L, R, R, L, R, R → BARELY SURVIVES
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 45 | 45 |
| R2 | 60 | 70 | 50 | 35 |
| R3 | 50 | 75 | 65 | 45 |
| R4 | 60 | 70 | 50 | 30 |
| R5 | 55 | 80 | 60 | 40 |
| R6 | 45 | 85 | 75 | 50 |

**Result:** SURVIVED! But DevTrust at 85 is dangerously close to 100. One more "agree with dev" choice would have killed the run.

---

## JSON Preview (Firestore Format)

This is what the `chaos_questions/scenario_behavior_001` document would look like:

```json
{
  "introText": "You're the QA Knight on a 4-person sprint team. You filed a P1 bug: the checkout page crashes on Firefox. Simple, right? Then Mike replied: \"Works fine on my machine.\" And now you're in the #bug-reports channel, about to fight for your bug's life. Balance the team. Resolve the chaos. Don't get fired.",
  "chatChannel": "#bug-reports",
  "resolvedEnding": "The sprint shipped. It wasn't perfect, but it was balanced. Mike respects your thoroughness. Sarah trusts your judgment calls. Alex told the team, \"That's how QA should work.\" You didn't just find the bug — you navigated the people. The QA Knight lives to test another day.",
  "firedEndings": {
    "quality0": "You let so many issues slide that a critical bug hit production. Customers flooded support. Sarah said, \"What's the point of having QA if nothing gets caught?\" Your desk was cleared by Friday.",
    "quality100": "You blocked every release with increasingly minor issues. The team started calling you \"The Wall.\" Sarah escalated: \"QA is a bottleneck, not a safety net.\" Your role was eliminated in the next reorg.",
    "devTrust0": "Mike stopped responding to your bug reports entirely. Alex found out the devs created a private Slack channel called #qa-complaints. When your contract came up for renewal, nobody advocated for you.",
    "devTrust100": "You agreed with every developer's assessment. \"Works on my machine? Must be fine then!\" Bugs piled up in production. When leadership asked why QA missed everything, Mike said, \"QA signed off on all of it.\" You took the blame.",
    "pm0": "Sarah escalated to the VP of Engineering: \"QA is blocking our entire roadmap.\" Despite your technical skills, you were reassigned to writing documentation. The new QA hire was told to \"be more flexible.\"",
    "pm100": "You became Sarah's yes-person. \"Ship it? Sure! Skip testing? No problem!\" Quality tanked, customers churned, and when the CEO asked what happened, Sarah said, \"QA told us it was ready.\" You were the scapegoat.",
    "deadline0": "The sprint deadline came and went. Then the next one. The client's patience ran out, the contract was pulled, and the whole team got reassigned. Sometimes being thorough means being too late.",
    "deadline100": "You rushed everything so fast that nobody — not even you — had time to actually verify anything. The release was so buggy it made Hacker News. The headline: \"Company ships untested checkout flow, loses $200K in failed transactions.\""
  },
  "characters": [
    { "id": "mike", "name": "Mike", "role": "Senior Developer", "emoji": "👨‍💻" },
    { "id": "sarah", "name": "Sarah", "role": "Product Manager", "emoji": "👑" },
    { "id": "alex", "name": "Alex", "role": "Tech Lead", "emoji": "🛡️" }
  ],
  "rounds": [
    {
      "title": "Cannot Reproduce",
      "messages": [
        { "characterId": "mike", "text": "I went through your steps on my machine. Everything works fine. Closing as Cannot Reproduce." },
        { "characterId": "sarah", "text": "@QA_Knight we're halfway through the sprint. Can you double-check before we reopen this?" }
      ],
      "reminderText": "Mike closed your bug as Cannot Reproduce.",
      "leftChoice": {
        "text": "Mike, what browser and OS version are you testing on?",
        "qualityDelta": 5,
        "devTrustDelta": 10,
        "pmDelta": -5,
        "deadlineDelta": -5
      },
      "rightChoice": {
        "text": "I just recorded a video of the bug. Here's the Loom link.",
        "qualityDelta": 10,
        "devTrustDelta": -5,
        "pmDelta": 5,
        "deadlineDelta": 0
      },
      "qaInsightLeft": "Asking for environment details turns a confrontation into collaborative debugging. Always start by aligning on the test setup.",
      "qaInsightRight": "Video evidence is powerful but can feel like a \"gotcha\" to developers. Great for proving bugs exist — just pair it with a collaborative tone."
    },
    {
      "title": "The Browser War",
      "messages": [
        { "characterId": "mike", "text": "Okay fine, I see it on Firefox. But Chrome works perfectly. Chrome is 90% of our traffic anyway." },
        { "characterId": "sarah", "text": "So this is Firefox-only? How critical is this really?" }
      ],
      "reminderText": "Mike confirmed the bug on Firefox but wants to ignore it because Chrome works.",
      "leftChoice": {
        "text": "We officially support Firefox. Our compatibility matrix requires it.",
        "qualityDelta": 10,
        "devTrustDelta": -10,
        "pmDelta": -5,
        "deadlineDelta": -5
      },
      "rightChoice": {
        "text": "Let me pull the actual analytics. I want real numbers before we decide.",
        "qualityDelta": 5,
        "devTrustDelta": 10,
        "pmDelta": 5,
        "deadlineDelta": -10
      },
      "qaInsightLeft": "Referencing official requirements is valid, but it can come across as rigid. Use policy as backup, not as your opening argument.",
      "qaInsightRight": "Data-driven decisions build trust with everyone. Numbers are harder to argue with than policies."
    },
    {
      "title": "The PM Pressure",
      "messages": [
        { "characterId": "sarah", "text": "Team, sprint review is Thursday. We're already behind on two stories. @QA_Knight — is this a release blocker or not?" },
        { "characterId": "alex", "text": "I'd say it depends on the user impact. What exactly breaks?" }
      ],
      "reminderText": "The PM wants a clear answer: blocker or not?",
      "leftChoice": {
        "text": "It breaks the checkout flow on Firefox. That's revenue impact. P1 blocker.",
        "qualityDelta": 15,
        "devTrustDelta": 5,
        "pmDelta": -15,
        "deadlineDelta": -10
      },
      "rightChoice": {
        "text": "Users can switch to Chrome to complete checkout. It's P2 — not a blocker.",
        "qualityDelta": -10,
        "devTrustDelta": 5,
        "pmDelta": 15,
        "deadlineDelta": 10
      },
      "qaInsightLeft": "Calling it a blocker is the honest call. It protects users, but it puts pressure on the PM and the deadline. Make sure you can defend the severity.",
      "qaInsightRight": "Workarounds reduce severity on paper, but \"just use a different browser\" is not a real solution for users. Be careful about downplaying real issues."
    },
    {
      "title": "The Fix Debate",
      "messages": [
        { "characterId": "mike", "text": "I can do a quick CSS hack to fix the layout in 2 hours. But the REAL fix needs a refactor of the render pipeline — that's 2 days." },
        { "characterId": "alex", "text": "The refactor would fix 3 other minor bugs too. But it's risky this close to release. What does QA think?" }
      ],
      "reminderText": "Quick hack (2 hours, risky) vs proper refactor (2 days, solid).",
      "leftChoice": {
        "text": "Go with the refactor. We'll do thorough testing. Let's fix this properly.",
        "qualityDelta": 10,
        "devTrustDelta": -5,
        "pmDelta": -15,
        "deadlineDelta": -15
      },
      "rightChoice": {
        "text": "The CSS hack is fine for now. Ship it, and we'll refactor next sprint.",
        "qualityDelta": -5,
        "devTrustDelta": 10,
        "pmDelta": 10,
        "deadlineDelta": 15
      },
      "qaInsightLeft": "Proper fixes prevent tech debt from piling up. But pushing for a 2-day refactor right before release can make you look like you don't understand business priorities.",
      "qaInsightRight": "Quick fixes ship products. Just make sure the tech debt ticket actually gets created and prioritized — not just forgotten."
    },
    {
      "title": "Testing Scope",
      "messages": [
        { "characterId": "sarah", "text": "The fix is merged. @QA_Knight how long do you need to test?" },
        { "characterId": "mike", "text": "It's a small change. Shouldn't take more than a quick sanity check, right?" }
      ],
      "reminderText": "The fix is in. How much testing do you demand?",
      "leftChoice": {
        "text": "Full regression on the checkout module. I need 3 hours.",
        "qualityDelta": 15,
        "devTrustDelta": -10,
        "pmDelta": -10,
        "deadlineDelta": -15
      },
      "rightChoice": {
        "text": "Targeted testing on the fix plus smoke test on happy paths. 45 minutes.",
        "qualityDelta": -5,
        "devTrustDelta": 10,
        "pmDelta": 10,
        "deadlineDelta": 10
      },
      "qaInsightLeft": "Full regression catches hidden regressions but can feel like overkill for a small fix. Over-testing burns team goodwill and deadline time.",
      "qaInsightRight": "Risk-based testing focuses effort where it matters most. Not every change needs full regression — knowing WHEN to go deep is a senior QA skill."
    },
    {
      "title": "Ship or Hold",
      "messages": [
        { "characterId": "alex", "text": "It's 4 PM Thursday. @QA_Knight found one more edge case — the fix breaks when the cart has 50+ items." },
        { "characterId": "sarah", "text": "Sprint review is in 2 hours. Can we ship?" },
        { "characterId": "mike", "text": "Nobody puts 50 items in their cart. That's an extreme edge case." }
      ],
      "reminderText": "Edge case found. Ship with a known issue or hold the release?",
      "leftChoice": {
        "text": "Hold the release. Edge cases become production incidents. I've seen it happen.",
        "qualityDelta": 15,
        "devTrustDelta": -5,
        "pmDelta": -20,
        "deadlineDelta": -10
      },
      "rightChoice": {
        "text": "Ship it. 95% works. I'll document the issue and we hotfix Monday.",
        "qualityDelta": -10,
        "devTrustDelta": 5,
        "pmDelta": 15,
        "deadlineDelta": 10
      },
      "qaInsightLeft": "Holding a release for an edge case is brave but risky politically. Make sure you can articulate the real-world risk, not just \"it might break.\"",
      "qaInsightRight": "Shipping with a known, documented issue is a valid strategy — IF the team commits to the hotfix. The danger is when \"Monday\" becomes \"never.\""
    }
  ]
}
```
