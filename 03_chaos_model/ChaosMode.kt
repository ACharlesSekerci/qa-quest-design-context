package com.whowantstobeaqa.game.model

data class ChaosCharacter(
    val id: String,
    val name: String,
    val role: String,
    val emoji: String
)

data class ChatMessage(
    val characterId: String,
    val text: String
)

data class ChaosChoice(
    val text: String,
    val qualityDelta: Int,
    val devTrustDelta: Int,
    val pmDelta: Int,
    val deadlineDelta: Int
)

data class ChaosRound(
    val title: String,
    val messages: List<ChatMessage>,
    val reminderText: String,
    val leftChoice: ChaosChoice,
    val rightChoice: ChaosChoice,
    val qaInsightLeft: String,
    val qaInsightRight: String,
    val trapChoice: ChaosChoice? = null,
    val qaInsightTrap: String? = null
)

enum class ChaosChoiceType { LEFT, RIGHT, TRAP }

data class ChaosScenario(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val difficulty: Int,
    val chatChannel: String,
    val introText: String,
    val characters: List<ChaosCharacter>,
    val rounds: List<ChaosRound>,
    val resolvedEnding: String,
    val firedEndings: Map<String, String>
) {
    val roundTimeSeconds: Int get() = (50 - (difficulty * 5)).coerceAtLeast(15)
    val fastThresholdSeconds: Int get() = roundTimeSeconds / 3
}

data class ChaosGameState(
    val scenario: ChaosScenario,
    val currentRound: Int = 0,
    val quality: Int = 50,
    val devTrust: Int = 50,
    val pm: Int = 50,
    val deadline: Int = 50,
    val isFinished: Boolean = false,
    val isFired: Boolean = false,
    val firedMeter: String? = null,
    val firedDirection: String? = null,
    val lastChoiceWasLeft: Boolean? = null,
    val criticalMeters: Map<String, String> = emptyMap()
)

object ChaosScenarioData {

    val ALL_SCENARIOS: List<ChaosScenario> by lazy {
        listOf(
            B1_IT_WORKS_ON_MY_MACHINE,
            B2_FRIDAY_DEPLOY_ROULETTE,
            B3_SCOPE_CREEP_AVALANCHE,
            B4_THE_BUG_NOBODY_BELIEVES,
            T1_THE_FLAKY_TEST_HAUNTING,
            T2_API_BREAKING_CHANGE,
            T3_THE_DATABASE_MIGRATION,
            T4_SECURITY_BREACH_DRILL
        )
    }

    private val B1_CHARACTERS = listOf(
        ChaosCharacter("mike", "Mike", "Senior Developer", "👨‍💻"),
        ChaosCharacter("sarah", "Sarah", "Product Manager", "👑"),
        ChaosCharacter("alex", "Alex", "Tech Lead", "🛡️")
    )

    val B1_IT_WORKS_ON_MY_MACHINE = ChaosScenario(
        id = "scenario_behavior_001",
        title = "It Works on My Machine",
        description = "You filed a P1 checkout crash on Firefox. The dev says it works fine. Navigate the team chat to resolve it — without getting fired.",
        category = "Behavior",
        difficulty = 1,
        chatChannel = "#bug-reports",
        introText = "You're the QA Knight on a 4-person sprint team. You filed a P1 bug: the checkout page crashes on Firefox. Simple, right? Then Mike replied: \"Works fine on my machine.\" And now you're in the #bug-reports channel, about to fight for your bug's life.\n\nBalance the team. Resolve the chaos. Don't get fired.",
        characters = B1_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "Cannot Reproduce",
                messages = listOf(
                    ChatMessage("mike", "Went through your steps on my machine. Works fine. Closing as Cannot Reproduce."),
                    ChatMessage("sarah", "@QA_Knight we're halfway through the sprint. Double-check before we reopen?")
                ),
                reminderText = "Mike closed your P1 bug as Cannot Reproduce.",
                leftChoice = ChaosChoice("Mike, what browser and OS version? Let's align on test setup first.", 10, 15, -15, -10),
                rightChoice = ChaosChoice("I recorded the bug on Loom. Timestamp 3:45 shows the crash clearly.", 15, -15, 5, 5),
                qaInsightLeft = "Aligning on environment first is the professional move. But Mike just called your bug invalid publicly — some players will want a faster answer.",
                qaInsightRight = "Video evidence ends debates instantly. But sending a Loom link after a dev said \"works fine\" feels like a public correction. Dev trust takes the hit.",
                trapChoice = ChaosChoice("Mike, maybe you should try turning your computer off and on again?", -5, -25, -10, -5),
                qaInsightTrap = "Technically correct. Professionally, career-ending. Never IT-crowd a senior dev in public — especially one who just closed your bug."
            ),
            ChaosRound(
                title = "The Escalation Question",
                messages = listOf(
                    ChatMessage("sarah", "DM: Hey, do we need to loop Alex in on this? Don't want to slow Mike down if it's nothing."),
                    ChatMessage("alex", "I'm in standup but available after. Ping me if you need backup.")
                ),
                reminderText = "Sarah's asking if you should escalate to Alex (tech lead).",
                leftChoice = ChaosChoice("Loop Alex in. Fresh eyes might unlock something the two of us missed.", 10, -10, -5, -10),
                rightChoice = ChaosChoice("I'll handle it with Mike directly first. Escalate if I'm blocked.", -5, 15, 10, 10),
                qaInsightLeft = "Bringing in the tech lead is the right call when communication breaks down. It also signals you couldn't handle it solo.",
                qaInsightRight = "Resolving conflicts at the lowest level builds trust. Just make sure you actually escalate when the bug warrants it — don't tough it out alone.",
                trapChoice = ChaosChoice("Drop the bug in #engineering with a screenshot. Visibility = priority.", 15, -25, -10, 10),
                qaInsightTrap = "Forcing public visibility 'works' — Mike will fix it fast just to stop the shame. He'll also remember this for the next 18 months."
            ),
            ChaosRound(
                title = "The Browser War",
                messages = listOf(
                    ChatMessage("mike", "Okay I see it on Firefox. But Chrome works. Chrome is 90% of our traffic anyway."),
                    ChatMessage("sarah", "So this is Firefox-only? How critical is this really?")
                ),
                reminderText = "Mike confirmed Firefox bug but wants to ignore it. Sarah needs a call.",
                leftChoice = ChaosChoice("Our Q2 compatibility matrix requires Firefox. This is non-negotiable.", 15, -20, -10, -5),
                rightChoice = ChaosChoice("Analytics say Firefox = 8% of checkout = \$14K/month at risk. That's real.", 10, 10, 15, -15),
                qaInsightLeft = "Using policy as a weapon works — until someone questions the policy. You won the round but made an enemy.",
                qaInsightRight = "Data speaks a language everyone respects. Dev trust and PM both go up. Cost: time to pull the numbers.",
                trapChoice = ChaosChoice("Works on Chrome? Ship it. Firefox users are masochists anyway.", -25, 10, 10, 15),
                qaInsightTrap = "The dev team will love you. Three months from now, when Firefox support is gone and the blog post hits Hacker News, you'll wish you hadn't."
            ),
            ChaosRound(
                title = "The Peer Pile-On",
                messages = listOf(
                    ChatMessage("alex", "I've seen Firefox issues like this before. Usually a CSS variable inheritance bug."),
                    ChatMessage("mike", "Honestly, who even uses Firefox? Half my friends switched to Brave."),
                    ChatMessage("sarah", "Team — let's not turn this into a debate. @QA_Knight, decision needed.")
                ),
                reminderText = "The team is splintering. Pick a direction.",
                leftChoice = ChaosChoice("Alex is onto something. Let me investigate the CSS variable theory.", 15, 10, -10, -15),
                rightChoice = ChaosChoice("Sarah's right. We're a Firefox bug. Decision is fix or workaround.", 5, -5, 15, 10),
                qaInsightLeft = "Following a strong technical lead saves time and shows humility. Just credit the source — Alex did the diagnostic work.",
                qaInsightRight = "Cutting off team debate keeps focus, but you might miss a real insight. Use this when the conversation is going in circles.",
                trapChoice = ChaosChoice("Mike's right. Let's just kill Firefox support next quarter.", -25, 5, 5, 15),
                qaInsightTrap = "Killing browser support is a 6-month project, not a Slack reaction. You just made a strategic decision in a chat thread. Sarah is taking notes."
            ),
            ChaosRound(
                title = "The PM Pressure",
                messages = listOf(
                    ChatMessage("sarah", "Sprint review is Thursday. Two stories already behind. @QA_Knight — is this a blocker or not?"),
                    ChatMessage("alex", "Depends on user impact. What actually breaks?")
                ),
                reminderText = "Sarah wants a clean answer. P1 or P2?",
                leftChoice = ChaosChoice("P1 blocker. Revenue impact. The spec literally defines this as P1.", 20, 5, -25, -15),
                rightChoice = ChaosChoice("P2 with a workaround. I'll add 'use Chrome on Firefox' to release notes.", -15, 10, 20, 10),
                qaInsightLeft = "Holding the P1 line protects users and integrity. It also just tanked Sarah's sprint plan. This is the most expensive kind of right answer.",
                qaInsightRight = "Workarounds reduce severity on paper. \"Just use Chrome\" is not a fix — but it's a ship-able compromise and Sarah needed one.",
                trapChoice = ChaosChoice("Is this a Mercury retrograde bug? Let me check the user's zodiac sign.", -15, -15, -25, -10),
                qaInsightTrap = "Sarah just opened a tab titled 'how to fire QA legally.' Use severity matrices. Do not use astrology."
            ),
            ChaosRound(
                title = "The Hallway Chat",
                messages = listOf(
                    ChatMessage("mike", "DM: Hey... why do you make this so hard? It's a tiny browser bug."),
                    ChatMessage("mike", "DM: Feels like every sprint you find a way to block one of my tickets.")
                ),
                reminderText = "Mike is venting privately. He feels personally targeted.",
                leftChoice = ChaosChoice("Mike, my job is to find bugs. I'm not blocking you — I'm doing my role.", 15, -20, 0, -5),
                rightChoice = ChaosChoice("You're right that I push hard. Want to pair on the next ticket early so we catch issues together?", 5, 25, 5, -10),
                qaInsightLeft = "Defending your role is sometimes necessary. Just know that 'doing my job' is what every defensive employee says — it shuts down dialogue.",
                qaInsightRight = "Offering to pair is leadership-tier QA. You acknowledged Mike's feeling without conceding the bug. Dev trust through real partnership.",
                trapChoice = ChaosChoice("Sent you a 'this is fine' dog meme 🔥 + a coffee via DoorDash. Let's talk Monday after sleep.", 10, 20, 10, 10),
                qaInsightTrap = "🎯 JACKPOT — Your weird thinking worked! Disarming a tense moment with humor + a small human gesture is real leadership. You named nothing, defended nothing, and Mike felt seen. He'll bring his A-game next sprint."
            ),
            ChaosRound(
                title = "The Fix Debate",
                messages = listOf(
                    ChatMessage("mike", "CSS hack: 2 hours. Real fix (refactor the render pipeline): 2 days."),
                    ChatMessage("alex", "Refactor would also fix 3 other minor bugs. But risky this close to release. QA call?")
                ),
                reminderText = "2-hour hack vs 2-day refactor. Your call.",
                leftChoice = ChaosChoice("Refactor. I'll do full regression. Fixes three other bugs for free.", 15, 10, -25, -25),
                rightChoice = ChaosChoice("Ship the hack. File a tech debt ticket for the refactor next sprint.", -15, -10, 25, 20),
                qaInsightLeft = "Proper fixes prevent tech debt. But demanding a 2-day refactor right before release makes PMs question whether you understand timelines.",
                qaInsightRight = "Quick fixes ship products. The tech debt ticket is a promise — keep it. When tech debt tickets die, they take QA credibility with them.",
                trapChoice = ChaosChoice("Wrap the crash in try-catch and log errors to /dev/null.", -30, 10, 15, 20),
                qaInsightTrap = "The bug is invisible now! Also the app is haunted. Silent catch blocks are how legacy systems become horror stories told around campfires."
            ),
            ChaosRound(
                title = "The PR Review",
                messages = listOf(
                    ChatMessage("mike", "PR is up. Tagged you for review. Title: '[QA approved] Fix Firefox checkout crash'"),
                    ChatMessage("alex", "Heads up — Mike marked it [QA approved] in the title. Did you preview it already?")
                ),
                reminderText = "Mike pre-stamped his own PR with 'QA approved' before you reviewed it.",
                leftChoice = ChaosChoice("Mike, please remove the [QA approved] tag — that's my call to make, not yours.", 15, -15, -10, -10),
                rightChoice = ChaosChoice("Tag aside — let me actually review the PR. 15 minutes.", 10, 10, 5, -5),
                qaInsightLeft = "Defending QA's authority on sign-offs is important, but doing it via the title bar feels petty. Have the conversation, then review.",
                qaInsightRight = "Skipping the politics and going straight to the work signals confidence. Fix the label later, after you actually know if the code is good.",
                trapChoice = ChaosChoice("Approved! Ship it. You tested manually, right?", -25, 15, 15, 20),
                qaInsightTrap = "You just rubber-stamped a PR you didn't read. Mike will do this every time now. The next bug isn't 'his' — it's yours."
            ),
            ChaosRound(
                title = "Testing Scope",
                messages = listOf(
                    ChatMessage("sarah", "Fix is merged. @QA_Knight how long do you need to test?"),
                    ChatMessage("mike", "It's a small change. Quick sanity check, right?")
                ),
                reminderText = "Fix is in. Test deep or test smart?",
                leftChoice = ChaosChoice("Full regression on the checkout module. I need 3 hours.", 20, -15, -15, -25),
                rightChoice = ChaosChoice("Targeted testing on the fix + smoke test on happy paths. 45 minutes.", -10, 15, 15, 15),
                qaInsightLeft = "Full regression catches hidden regressions. It also burns three hours of team goodwill on a small fix. The price of thoroughness is real.",
                qaInsightRight = "Risk-based testing is a senior QA skill. Knowing when NOT to go deep is as valuable as knowing when to. Just make sure you documented what you skipped.",
                trapChoice = ChaosChoice("I'll run the tests in my head. I have a good feeling about this one.", -30, -20, 5, 25),
                qaInsightTrap = "Intuition is a QA superpower. Running tests in your head is not. If this was a good idea, we wouldn't have QA."
            ),
            ChaosRound(
                title = "Ship or Hold",
                messages = listOf(
                    ChatMessage("alex", "4 PM Thursday. @QA_Knight found one more edge case — the fix breaks with 50+ items in cart."),
                    ChatMessage("sarah", "Sprint review in 2 hours. Can we ship?"),
                    ChatMessage("mike", "Nobody puts 50 items in a cart. That's an extreme edge case.")
                ),
                reminderText = "Final call. Ship with a known bug or hold the release?",
                leftChoice = ChaosChoice("Hold. 50+ cart is rare but this is literally my job. Ship Monday.", 25, -10, -30, -20),
                rightChoice = ChaosChoice("Ship. Document the edge case. Hotfix Monday if anyone actually hits it.", -20, 10, 25, 20),
                qaInsightLeft = "Holding a release is career-defining. If you were right about the edge case, you're a hero. If you were wrong, you're the QA who blew up the sprint.",
                qaInsightRight = "Shipping with a documented known issue is valid — IF the team actually ships the hotfix. 'Monday' becomes 'never' faster than you think.",
                trapChoice = ChaosChoice("Ship with 'known issues' in release notes. Users read those, right?", -25, 5, 15, 20),
                qaInsightTrap = "Nobody reads release notes. Not users, not devs, not the person who wrote them. Release notes are bugs' witness protection program."
            )
        ),
        resolvedEnding = "The sprint shipped. It wasn't perfect, but it was balanced. Mike respects your thoroughness. Sarah trusts your judgment calls. Alex told the team, \"That's how QA should work.\"\n\nYou didn't just find the bug — you navigated the people. The QA Knight lives to test another day.",
        firedEndings = mapOf(
            "quality_0" to "You let so many issues slide that a critical bug hit production. Customers flooded support. Sarah said, \"What's the point of having QA if nothing gets caught?\" Your desk was cleared by Friday.",
            "quality_100" to "You blocked every release with increasingly minor issues. The team started calling you \"The Wall.\" Sarah escalated: \"QA is a bottleneck, not a safety net.\" Your role was eliminated in the next reorg.",
            "devTrust_0" to "Mike stopped responding to your bug reports entirely. Alex found out the devs created a private Slack channel called #qa-complaints. When your contract came up for renewal, nobody advocated for you.",
            "devTrust_100" to "You agreed with every developer's assessment. \"Works on my machine? Must be fine then!\" Bugs piled up in production. When leadership asked why QA missed everything, Mike said, \"QA signed off on all of it.\" You took the blame.",
            "pm_0" to "Sarah escalated to the VP of Engineering: \"QA is blocking our entire roadmap.\" Despite your technical skills, you were reassigned to writing documentation. The new QA hire was told to \"be more flexible.\"",
            "pm_100" to "You became Sarah's yes-person. \"Ship it? Sure! Skip testing? No problem!\" Quality tanked, customers churned, and when the CEO asked what happened, Sarah said, \"QA told us it was ready.\" You were the scapegoat.",
            "deadline_0" to "The sprint deadline came and went. Then the next one. The client's patience ran out, the contract was pulled, and the whole team got reassigned. Sometimes being thorough means being too late.",
            "deadline_100" to "You rushed everything so fast that nobody — not even you — had time to actually verify anything. The release was so buggy it made Hacker News. The headline: \"Company ships untested checkout flow, loses \$200K in failed transactions.\""
        )
    )

    // ── B2: Friday Deploy Roulette ──────────────────────────────────

    private val B2_CHARACTERS = listOf(
        ChaosCharacter("dave", "Dave", "DevOps Engineer", "🔧"),
        ChaosCharacter("lisa", "Lisa", "Engineering Manager", "👑"),
        ChaosCharacter("raj", "Raj", "Backend Developer", "💻")
    )

    val B2_FRIDAY_DEPLOY_ROULETTE = ChaosScenario(
        id = "scenario_behavior_002",
        title = "Friday Deploy Roulette",
        description = "It's Friday at 2 PM. Lisa wants to deploy the payment integration today. Marketing already told customers. What could go wrong?",
        category = "Behavior",
        difficulty = 2,
        chatChannel = "#deployments",
        introText = "It's Friday at 2 PM. Lisa just announced the team needs to deploy the new payment integration today — marketing already promised it to customers for Monday. Dave says the pipeline is green. Raj just pushed a \"small last-minute fix.\" Everything is fine. Probably. Welcome to Friday Deploy Roulette.",
        characters = B2_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Friday Plan",
                messages = listOf(
                    ChatMessage("lisa", "Team, we need to ship the payment integration today. Marketing already announced Monday availability to enterprise clients."),
                    ChatMessage("dave", "Pipeline is green. I can deploy to production in 30 minutes."),
                    ChatMessage("raj", "I just pushed a last-minute fix for a timezone edge case. Should be fine.")
                ),
                reminderText = "Last-minute code change + Friday deploy. What could go wrong?",
                leftChoice = ChaosChoice("Can we see Raj's test results for that last commit before we deploy?", 5, 5, -10, -5),
                rightChoice = ChaosChoice("Pipeline is green, let's move. We can verify in staging.", -5, 10, 10, 5),
                qaInsightLeft = "Reviewing last-minute changes before deploy is standard practice. Small delays now prevent big rollbacks later.",
                qaInsightRight = "Trusting CI/CD pipelines is fine — that's why they exist. But \"last-minute fixes\" are the #1 cause of Friday incidents."
            ),
            ChaosRound(
                title = "The Flaky Test",
                messages = listOf(
                    ChatMessage("dave", "Heads up — Raj's commit has one test failing. It's the same flaky test that's been intermittent for weeks."),
                    ChatMessage("raj", "It's a known flaky test. Passes on re-run every time. I've verified the feature manually.")
                ),
                reminderText = "A test is failing, but the team says it's \"known flaky.\"",
                leftChoice = ChaosChoice("Fix the flaky test before we deploy. We can't normalize ignoring failures.", 15, -10, -10, -15),
                rightChoice = ChaosChoice("Re-run the pipeline. If it passes on retry, we proceed.", -5, 10, 5, 10),
                qaInsightLeft = "Flaky tests erode trust in the entire test suite. But fixing them right before a deploy is terrible timing.",
                qaInsightRight = "Re-running is pragmatic but masks the root cause. Track flaky tests separately — don't let them become invisible."
            ),
            ChaosRound(
                title = "The Staging Slowdown",
                messages = listOf(
                    ChatMessage("dave", "Staging deploy is done. Everything looks good except... the /checkout endpoint is responding 40% slower than usual."),
                    ChatMessage("lisa", "40% slower? Is that within acceptable range?")
                ),
                reminderText = "Staging shows a 40% performance regression on a critical endpoint.",
                leftChoice = ChaosChoice("40% is outside our SLA. We need to investigate before going to production.", 10, 5, -15, -10),
                rightChoice = ChaosChoice("Staging has weaker hardware. Let's check the code diff — if nothing touches that path, it's the environment.", 5, 10, 5, -5),
                qaInsightLeft = "Performance regressions compound under production load. 40% slower in staging could mean 200% slower with real traffic.",
                qaInsightRight = "Comparing environments is smart. Just make sure your staging environment actually represents production conditions."
            ),
            ChaosRound(
                title = "The Error Spike",
                messages = listOf(
                    ChatMessage("dave", "Production deploy started. Monitoring dashboards up. Error rate is... 0.3%, slightly above our baseline of 0.1%."),
                    ChatMessage("raj", "That could just be noise. New code paths always show a slight bump initially.")
                ),
                reminderText = "Error rate is 3x the baseline right after deploy.",
                leftChoice = ChaosChoice("0.3% is 3x our baseline. Pause the rollout and investigate the errors.", 10, -5, -15, -10),
                rightChoice = ChaosChoice("Give it 10 minutes to stabilize. Monitor closely. If it doesn't drop, we rollback.", -5, 5, 10, 5),
                qaInsightLeft = "A 3x error increase is significant even if the absolute number seems small. At scale, 0.3% means thousands of failed transactions.",
                qaInsightRight = "Giving deploys time to stabilize is reasonable. Set a hard deadline for when you'll pull the trigger on rollback."
            ),
            ChaosRound(
                title = "The Twitter Report",
                messages = listOf(
                    ChatMessage("lisa", "It's been 15 minutes. Error rate settled at 0.2%. But one customer just reported a payment failure on Twitter."),
                    ChatMessage("dave", "I can rollback in 5 minutes. But we'd lose the whole deploy and Monday's deadline.")
                ),
                reminderText = "A customer reported a failure publicly. Rollback or investigate?",
                leftChoice = ChaosChoice("One customer report means more are silently failing. Roll back now.", 15, -5, -15, -10),
                rightChoice = ChaosChoice("0.2% is near baseline. The Twitter report could be unrelated. Let's check the logs first.", -10, 10, 10, 5),
                qaInsightLeft = "For every customer who reports a problem, there are 10-100 who silently leave. Social media reports are the tip of the iceberg.",
                qaInsightRight = "Correlating reports with actual errors is the right instinct. Just don't let investigation become an excuse to avoid action."
            ),
            ChaosRound(
                title = "The Weekend Gamble",
                messages = listOf(
                    ChatMessage("lisa", "It's 5:30 PM Friday. Deploy is live. Error rate is 0.15% — almost baseline. But Raj's edge cases haven't been fully tested."),
                    ChatMessage("dave", "I can set up PagerDuty alerts. If anything spikes overnight, I'll roll back from home."),
                    ChatMessage("raj", "I'm honestly not comfortable leaving untested edge cases in production over the weekend.")
                ),
                reminderText = "5:30 PM Friday. Leave untested code live over the weekend, or roll back?",
                leftChoice = ChaosChoice("Roll back. We'll test the edge cases Monday and redeploy with confidence.", 15, -5, -20, -10),
                rightChoice = ChaosChoice("Set up the alerts. Edge cases are low-probability. If monitoring is clean, we're fine.", -10, 10, 15, 10),
                qaInsightLeft = "Rolling back a \"working\" deploy takes courage. But leaving untested code in production over a weekend is how 3 AM incidents happen.",
                qaInsightRight = "Monitoring and alerting is a valid safety net — if someone actually responds. Make sure the on-call engineer knows what to watch for."
            )
        ),
        resolvedEnding = "The deploy survived Friday and the weekend. Monday morning, the payment integration went live without a hitch. Dave's monitoring caught a minor blip Saturday night, but it resolved itself. Lisa told the VP, \"We shipped on time because the team balanced speed with caution.\" Raj slept well. The QA Knight earned the team's trust — not by blocking the deploy, but by knowing when to push and when to bend.",
        firedEndings = mapOf(
            "quality_0" to "The deploy went out with no testing, no monitoring, and no plan. Saturday at 2 AM, payments started failing silently. By Monday, \$47K in transactions had been lost. Lisa's email: \"Who approved this deploy?\" Your name was the only one on the sign-off sheet.",
            "quality_100" to "You demanded full regression, load testing, security audit, and a two-week burn-in period — for a CSS fix and a timezone edge case. The team missed the Monday deadline, enterprise clients threatened to cancel, and Lisa told HR, \"QA doesn't understand business timelines.\"",
            "devTrust_0" to "You questioned every line of Raj's code, re-ran Dave's pipeline three times, and demanded manual verification of every automated test. Dave said, \"I've never seen someone trust a CI pipeline less than you.\" Raj started committing to a branch you couldn't see.",
            "devTrust_100" to "\"Pipeline is green? Ship it. Raj tested manually? Good enough.\" You rubber-stamped every decision. When the payment bug hit production, the postmortem asked: \"What did QA actually verify?\" Nobody had a good answer.",
            "pm_0" to "Lisa's Monday morning message to leadership: \"QA blocked our deploy, missed our client commitment, and has no plan for when we CAN deploy.\" Your manager scheduled a \"career alignment\" meeting. You know what that means.",
            "pm_100" to "You said yes to the Friday deploy, yes to skipping tests, yes to ignoring the staging slowdown. When the payment system crashed Sunday, Lisa told the CEO, \"QA validated everything.\" You validated nothing.",
            "deadline_0" to "The deploy window closed. Then re-opened. Then closed again. Three weeks of \"almost ready\" later, the enterprise clients signed with a competitor. The project was shelved. \"We had the feature built,\" Lisa said. \"We just couldn't ship it.\"",
            "deadline_100" to "You pushed the team to deploy so fast that nobody verified the database migration script. The deploy went out in 8 minutes flat — a new record. It also corrupted 12,000 customer payment records. The rollback took 6 hours."
        )
    )

    // ── B3: Scope Creep Avalanche ───────────────────────────────────

    private val B3_CHARACTERS = listOf(
        ChaosCharacter("karen", "Karen", "VP of Product", "👔"),
        ChaosCharacter("tom", "Tom", "Scrum Master", "📋"),
        ChaosCharacter("nina", "Nina", "Frontend Developer", "🎨")
    )

    val B3_SCOPE_CREEP_AVALANCHE = ChaosScenario(
        id = "scenario_behavior_003",
        title = "Scope Creep Avalanche",
        description = "Mid-sprint. Everything was planned. Then the VP walked in with 'just one small request.' Then another. Then another.",
        category = "Behavior",
        difficulty = 3,
        chatChannel = "#sprint-planning",
        introText = "You're mid-sprint. Everything was planned, estimated, and committed. Then Karen, the VP of Product, walked into the standup with \"just one small request.\" That request turned into three. Then five. Your test plan is melting. The sprint is collapsing. And nobody seems worried except you.",
        characters = B3_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The \"Small\" Request",
                messages = listOf(
                    ChatMessage("karen", "Hey team! The CEO saw a competitor's feature and wants us to add a \"quick share\" button. Super simple — just a button. Can we squeeze it in?"),
                    ChatMessage("tom", "Sprint is pretty full. But it's just a button, right? @Nina how long?"),
                    ChatMessage("nina", "The button is easy. But the sharing logic needs a new API endpoint and permission checks. That's not \"just a button.\"")
                ),
                reminderText = "VP wants to add a feature mid-sprint. Dev says it's bigger than it looks.",
                leftChoice = ChaosChoice("Nina's right — this needs new test cases for permissions, API, and sharing. Scope it for next sprint.", 10, 10, -10, -5),
                rightChoice = ChaosChoice("If the API is partially built, we could add the button now and test sharing as a fast-follow.", -5, 5, 10, -5),
                qaInsightLeft = "Pushing back on scope creep protects sprint quality. But saying \"next sprint\" to a VP requires political capital.",
                qaInsightRight = "Partial delivery can work if boundaries are clear. The risk is \"fast-follow\" becoming \"never-follow.\""
            ),
            ChaosRound(
                title = "The Second Request",
                messages = listOf(
                    ChatMessage("karen", "Great news — the CEO also wants dark mode before the investor demo next week. It's mostly CSS, right?"),
                    ChatMessage("nina", "\"Mostly CSS\" is what people say when they've never implemented dark mode. Every component needs a theme variant. 47 screens."),
                    ChatMessage("tom", "@QA_Knight this will affect your test coverage. What's the impact?")
                ),
                reminderText = "Second feature request. Your test plan is already stretched thin.",
                leftChoice = ChaosChoice("Dark mode touches every screen. I'd need to double my test matrix. Not possible without cutting something.", 10, 5, -15, -10),
                rightChoice = ChaosChoice("We could do dark mode for the 5 most-visible screens only. I'll test those and we ship the rest later.", -5, 10, 10, 5),
                qaInsightLeft = "Being honest about testing limitations builds credibility. But when you say \"not possible,\" have an alternative ready.",
                qaInsightRight = "Scoping to high-impact screens is smart prioritization. Just make sure \"later\" has a real ticket and date."
            ),
            ChaosRound(
                title = "The Cut Debate",
                messages = listOf(
                    ChatMessage("tom", "We're over capacity. Something has to give. Cut the analytics dashboard or reduce testing time."),
                    ChatMessage("karen", "Analytics is a board-level commitment. We absolutely cannot cut that."),
                    ChatMessage("nina", "If we cut testing time, I'm going to be fixing production bugs at 11 PM.")
                ),
                reminderText = "The team wants to cut testing time to fit everything in the sprint.",
                leftChoice = ChaosChoice("Cutting testing means shipping bugs to users. I'd rather cut scope and deliver with confidence.", 15, 5, -15, 5),
                rightChoice = ChaosChoice("I can prioritize critical path testing and skip edge cases. Faster but we accept some risk.", -10, 5, 10, 10),
                qaInsightLeft = "Protecting testing time shows you understand quality's value. But propose WHAT to cut — don't just say \"cut scope.\"",
                qaInsightRight = "Risk-based testing is legitimate. Document what you skipped and why, so no one is surprised."
            ),
            ChaosRound(
                title = "The Overtime Push",
                messages = listOf(
                    ChatMessage("karen", "I talked to the CEO. Share button, dark mode, and analytics all ship. How about extra hours this weekend?"),
                    ChatMessage("tom", "I can't force overtime. But if people volunteer..."),
                    ChatMessage("nina", "I've already worked the last 3 weekends. I'm not volunteering.")
                ),
                reminderText = "VP is pushing for overtime to fit everything. Team is burning out.",
                leftChoice = ChaosChoice("Overtime leads to mistakes. Tired devs write buggy code and tired QA misses bugs. Negotiate scope, not hours.", 5, 10, -10, -10),
                rightChoice = ChaosChoice("I can work Saturday for critical test cases. But the team must commit to no more changes after that.", -5, -10, 15, 15),
                qaInsightLeft = "Protecting the team from burnout is a QA responsibility too. Exhausted teams produce more bugs than any test can catch.",
                qaInsightRight = "Volunteering shows commitment but sets a precedent. If you work one weekend, you'll be expected to work every weekend."
            ),
            ChaosRound(
                title = "The Demo Prep",
                messages = listOf(
                    ChatMessage("karen", "Investor demo in 2 days. I need polished happy path. Can QA make sure it works perfectly?"),
                    ChatMessage("nina", "Share button crashes if user has no profile picture. Edge case but could happen in the demo."),
                    ChatMessage("tom", "Can we hard-code a demo account with a profile pic to avoid it?")
                ),
                reminderText = "The team wants to hide a known bug for the investor demo.",
                leftChoice = ChaosChoice("We should fix the bug. Hiding issues from investors is a slippery slope.", 15, -10, -10, -15),
                rightChoice = ChaosChoice("Demo account is fine for a demo. But I'm filing the bug as P2 and it ships fixed next sprint. Deal?", -5, 10, 15, 5),
                qaInsightLeft = "Integrity matters, but demos are controlled environments. The risk is that \"demo hacks\" become permanent solutions.",
                qaInsightRight = "Pragmatic compromise. The P2 ticket ensures the fix doesn't get forgotten. QA's job isn't to block demos — it's to ensure honesty."
            ),
            ChaosRound(
                title = "The Sprint Review",
                messages = listOf(
                    ChatMessage("tom", "Sprint review time. We shipped share button (partially), dark mode (5 screens), and analytics. But 4 known bugs and zero edge case testing."),
                    ChatMessage("karen", "The CEO loved the demo! He wants to push this to production ASAP."),
                    ChatMessage("nina", "I'm not comfortable with those 4 bugs. Two of them affect checkout.")
                ),
                reminderText = "CEO wants immediate production push. 4 known bugs exist, 2 on checkout.",
                leftChoice = ChaosChoice("Two bugs affect checkout — that's revenue-impacting. Fix those before any production push.", 10, -5, -15, -10),
                rightChoice = ChaosChoice("Ship analytics and dark mode now. Hold share button until checkout bugs are fixed. Partial release.", 5, 10, 5, 5),
                qaInsightLeft = "Blocking a CEO-requested push is career-defining. You better have the data to back it up — severity, impact, revenue risk.",
                qaInsightRight = "Partial releases are QA's secret weapon. Ship what's safe, hold what's not, and everyone gets something."
            )
        ),
        resolvedEnding = "The sprint was messy. Scope crept in, deadlines shifted, plans changed three times. But you held the line where it mattered — checkout bugs were fixed, the demo went smoothly, and the team didn't burn out. Karen told the CEO, \"Our QA team kept us honest without slowing us down.\" Tom gave you a shout-out in the retro. Nina sent you a Slack message: \"Thanks for having my back.\"",
        firedEndings = mapOf(
            "quality_0" to "You said yes to everything — cut testing, skipped edge cases, ignored bugs. The share button crashed for 3% of users. Analytics showed wrong numbers to the board. Karen's email to the CTO: \"QA didn't catch any of this.\"",
            "quality_100" to "You demanded full regression for every change, blocked the demo, and insisted on testing all 47 screens for dark mode. The sprint delivered nothing. Karen told the board, \"Our QA process is preventing us from shipping.\"",
            "devTrust_0" to "You rewrote Nina's test data, questioned Tom's estimates publicly, and CC'd Karen on every bug report. Nina started merging PRs without waiting for your review. Tom removed QA from sprint planning.",
            "devTrust_100" to "\"Nina says it's fine? Ship it. Tom says we have capacity? Sure.\" You deferred every decision. When bugs hit production, the retro conclusion: \"QA provided no independent verification.\"",
            "pm_0" to "You said no to the share button, no to dark mode, no to overtime, and no to the demo compromise. Karen stopped inviting you to meetings. Your manager got a call: \"Is your QA person a team player?\"",
            "pm_100" to "You agreed to every request. Sprint velocity became meaningless. The team burned out, quality tanked, and when the board asked why the product was buggy, Karen said, \"QA approved every release.\"",
            "deadline_0" to "\"Let's take one more day\" turned into one more week. The competitor launched first. The investors asked why demo features weren't live. Karen's answer: \"Testing delays.\"",
            "deadline_100" to "Everything shipped at once — untested, unpolished, unfinished. Dark mode had white text on white backgrounds. Share button shared wrong content. Analytics showed staging data."
        )
    )

    // ── B4: The Bug Nobody Believes ─────────────────────────────────

    private val B4_CHARACTERS = listOf(
        ChaosCharacter("jorge", "Jorge", "Senior Backend Dev", "🧑‍💻"),
        ChaosCharacter("priya", "Priya", "Director of Engineering", "👔"),
        ChaosCharacter("chen", "Chen", "Customer Support Lead", "📞")
    )

    val B4_THE_BUG_NOBODY_BELIEVES = ChaosScenario(
        id = "scenario_behavior_004",
        title = "The Bug Nobody Believes",
        description = "Customers say orders are duplicating. Dev says the system is fine. You reproduced it once. Prove a ghost bug is real.",
        category = "Behavior",
        difficulty = 4,
        chatChannel = "#production-support",
        introText = "Three customers reported the same issue: orders are duplicating randomly. Jorge checked the logs and says there's nothing wrong. Priya thinks it's user error. Chen is getting more tickets every hour. You've reproduced it once — but only once. Now you need to prove a ghost bug is real before it costs the company real money.",
        characters = B4_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Report",
                messages = listOf(
                    ChatMessage("chen", "We've had 3 more duplicate order tickets in the last hour. Customers are getting charged twice. This is escalating fast."),
                    ChatMessage("jorge", "I checked the order service logs. No duplicate writes. No race conditions. The system is working as designed."),
                    ChatMessage("priya", "Could customers be double-clicking the submit button? We see that sometimes.")
                ),
                reminderText = "Customers are reporting duplicate orders. Dev says system is fine.",
                leftChoice = ChaosChoice("I reproduced it once on staging. It happens when the network is slow and user refreshes during checkout. Let me get consistent steps.", 5, 10, -5, -10),
                rightChoice = ChaosChoice("Let's check the payment gateway logs on their side. If duplicates exist in Stripe, it's not user error.", 10, -5, 5, -5),
                qaInsightLeft = "Getting consistent repro steps is the gold standard. But it takes time — and customers are losing money right now.",
                qaInsightRight = "External data (payment gateway logs) is undeniable evidence. It shifts the conversation from \"if\" to \"where.\""
            ),
            ChaosRound(
                title = "The Evidence Gap",
                messages = listOf(
                    ChatMessage("jorge", "I added extra logging and ran 50 test orders. Zero duplicates. I'm telling you, the code is clean."),
                    ChatMessage("chen", "We're now at 12 tickets. One customer was charged \$890 twice. They're threatening to dispute with their bank.")
                ),
                reminderText = "Dev can't reproduce it. Customer impact is growing.",
                leftChoice = ChaosChoice("Jorge, your tests used ideal conditions. The bug might be latency-dependent. Can we add network throttling?", 10, -10, -5, -5),
                rightChoice = ChaosChoice("Chen, get the exact timestamps and order IDs from affected customers. I need to trace these specific requests.", 5, 10, -5, -10),
                qaInsightLeft = "Challenging test conditions (not conclusions) is diplomatic. \"Your test was too perfect\" is easier to hear than \"your code is broken.\"",
                qaInsightRight = "Working with real production data turns abstract reports into concrete evidence. Always trace from the customer back to the code."
            ),
            ChaosRound(
                title = "The Breakthrough",
                messages = listOf(
                    ChatMessage("jorge", "Okay... I see it. When the payment callback takes more than 3 seconds, the frontend retries. The backend doesn't deduplicate. A contractor added the retry logic last quarter."),
                    ChatMessage("priya", "So it IS a real bug? How many customers are affected?")
                ),
                reminderText = "Bug is confirmed. Now the question is: how bad is it?",
                leftChoice = ChaosChoice("We need to query production to find every duplicate order. Full impact assessment before we decide next steps.", 10, 5, -15, -15),
                rightChoice = ChaosChoice("We know the cause. Deploy a hotfix to add idempotency checks now. Count the damage after.", 5, 10, 5, 10),
                qaInsightLeft = "Impact assessment gives the full picture. But every hour you spend counting is another hour customers might get double-charged.",
                qaInsightRight = "Fix-first is tempting, but shipping a hotfix without understanding the scope means you might miss related issues."
            ),
            ChaosRound(
                title = "The Blame Game",
                messages = listOf(
                    ChatMessage("priya", "I briefed the CEO. He wants to know who approved the contractor's code without review. The code review history shows... no QA sign-off."),
                    ChatMessage("jorge", "QA wasn't involved in that sprint. The contractor's PR was merged by the previous tech lead."),
                    ChatMessage("priya", "@QA_Knight — why wasn't QA reviewing contractor PRs?")
                ),
                reminderText = "Leadership is looking for someone to blame. The spotlight is on you.",
                leftChoice = ChaosChoice("QA wasn't included in the review process for that sprint. We should fix the process — mandatory QA review for payment PRs.", 5, 5, -10, -5),
                rightChoice = ChaosChoice("The priority right now is fixing the bug and refunding customers. We can do a proper postmortem after.", -5, 5, 15, 10),
                qaInsightLeft = "Advocating for process improvement is valuable, but doing it while the fire is burning can look like deflection.",
                qaInsightRight = "Redirecting from blame to action shows leadership. The postmortem is the right place for process discussions."
            ),
            ChaosRound(
                title = "The Hotfix Risk",
                messages = listOf(
                    ChatMessage("jorge", "Hotfix is ready. Idempotency key added. But I can only test with synthetic data — not real payment data."),
                    ChatMessage("chen", "We're at 31 duplicate orders. Can we PLEASE ship this fix TODAY?"),
                    ChatMessage("priya", "What's QA's confidence level on this hotfix?")
                ),
                reminderText = "Hotfix ready but only tested with synthetic data. 31 customers affected.",
                leftChoice = ChaosChoice("I need 2 hours to set up a payment sandbox that simulates the slow-callback scenario.", 15, -10, -10, -15),
                rightChoice = ChaosChoice("Idempotency check is straightforward. I'll review the code, run synthetic tests, and we ship within the hour.", -10, 10, 10, 10),
                qaInsightLeft = "Testing under realistic conditions is ideal. But 2 hours means more double-charges. Sometimes \"good enough\" testing saves more users.",
                qaInsightRight = "Code review + synthetic tests is valid for an idempotency check. Monitor production closely after deploy."
            ),
            ChaosRound(
                title = "The Customer Decision",
                messages = listOf(
                    ChatMessage("priya", "Hotfix deployed. No new duplicates in 30 minutes. Now — 31 customers were double-charged. Proactive refund or wait for them to contact us?"),
                    ChatMessage("chen", "Proactive refunds cost \$14,000 upfront. Some customers haven't even noticed yet."),
                    ChatMessage("jorge", "If we wait, some will dispute through their banks. Chargebacks cost more and damage our payment processor reputation.")
                ),
                reminderText = "31 customers double-charged. Proactive refund or wait?",
                leftChoice = ChaosChoice("Proactive refund. Every day we wait increases chargeback risk. Include an apology email.", 10, 5, -10, 5),
                rightChoice = ChaosChoice("Refund customers who contacted us. Monitor for disputes on the rest. Save cash and avoid alarming quiet customers.", -10, 5, 15, 5),
                qaInsightLeft = "Proactive refunds build long-term trust. The \$14K is nothing compared to chargeback fees and reputation damage.",
                qaInsightRight = "Selective refunds save money short-term. But if an un-refunded customer posts on social media, the damage is 10x the savings."
            )
        ),
        resolvedEnding = "The duplicate order bug was found, fixed, and all affected customers were handled. The postmortem led to two process changes: mandatory QA review for payment PRs and automatic idempotency checks for every payment endpoint. Jorge admitted, \"I should have believed you from the start.\" Priya told the CEO, \"Our QA team turned a potential crisis into a process improvement.\" Chen sent you a gift card with a note: \"Thanks for fighting for our customers.\"",
        firedEndings = mapOf(
            "quality_0" to "You dismissed customer reports, agreed the system was fine, and told Chen to investigate \"user error.\" A week later, 200+ customers were double-charged. Chargebacks cost \$45K. The CEO's email: \"How did QA miss this?\"",
            "quality_100" to "You insisted on reproducing the bug 100 times, building an automated regression suite, and auditing every payment endpoint. The hotfix took 2 weeks. Customer count hit 150 and the payment processor flagged the account.",
            "devTrust_0" to "You publicly blamed Jorge, leaked the contractor's PR to leadership, and demanded code access to every microservice. Jorge stopped contributing: \"If QA is going to rewrite everything, why do you need developers?\"",
            "devTrust_100" to "\"Jorge says it's not a bug? Then it's not a bug.\" You took the developer's word every time. Your credibility evaporated when duplicates kept coming.",
            "pm_0" to "You pushed for full impact assessment while customers were being double-charged, blocked the hotfix for more testing, and insisted on a formal process review. Priya's message: \"QA is prioritizing process over people.\"",
            "pm_100" to "You agreed to wait for complaints, skip sandbox testing, and skip the postmortem. When the same bug appeared 3 months later, Priya asked, \"Didn't we fix this?\" You had no documentation and no answer.",
            "deadline_0" to "Reproducing: 3 days. Impact assessment: 2 days. Hotfix testing: 2 days. By the time you were ready, 150 customers were double-charged and the story was on TechCrunch.",
            "deadline_100" to "You shipped the hotfix in 20 minutes without testing. It introduced a new bug: ALL orders were rejected, not just duplicates. Revenue dropped to zero for 4 hours."
        )
    )

    // ── T1: The Flaky Test Haunting ─────────────────────────────────

    private val T1_CHARACTERS = listOf(
        ChaosCharacter("max", "Max", "SDET / Automation Engineer", "🤖"),
        ChaosCharacter("yuki", "Yuki", "Release Manager", "🚀"),
        ChaosCharacter("omar", "Omar", "Platform Engineer", "⚙️")
    )

    val T1_THE_FLAKY_TEST_HAUNTING = ChaosScenario(
        id = "scenario_technical_001",
        title = "The Flaky Test Haunting",
        description = "CI pipeline failed 4 times today. Different tests each time. Nobody trusts the test suite. Fix it before the team abandons testing.",
        category = "Technical",
        difficulty = 3,
        chatChannel = "#ci-cd-pipeline",
        introText = "The CI pipeline has failed 4 times today. Different tests each time. The team is frustrated — nobody trusts the test suite anymore. Max wrote most of the tests and insists they're fine. Yuki needs a green build for tomorrow's release. Omar says the infrastructure might be the problem. Everyone has a theory. Nobody has proof. Fix the pipeline before the team abandons testing altogether.",
        characters = T1_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Pipeline is Red",
                messages = listOf(
                    ChatMessage("yuki", "CI failed again. 4th time today. Different test each time. I can't cut a release with a red pipeline."),
                    ChatMessage("max", "These tests pass locally every time. It's an infrastructure issue — containers running out of memory or something."),
                    ChatMessage("omar", "Container memory is fine. I checked. Maybe the tests have timing dependencies?")
                ),
                reminderText = "Pipeline keeps failing with different tests. Everyone is blaming each other.",
                leftChoice = ChaosChoice("Let's look at the data. Pull the last 50 pipeline runs and see which tests fail most frequently.", 10, 5, -5, -10),
                rightChoice = ChaosChoice("Max, add retry logic to the flaky tests. That'll unblock the release while we investigate.", -10, 10, 10, 10),
                qaInsightLeft = "Data-driven debugging identifies the actual problem. Gut feelings about \"infra\" vs \"tests\" just create blame cycles.",
                qaInsightRight = "Retry logic is a band-aid, not a cure. It hides problems and makes the suite slower. But it does unblock releases today."
            ),
            ChaosRound(
                title = "The Data Reveals",
                messages = listOf(
                    ChatMessage("max", "I pulled the data. 8 tests fail intermittently. 3 use the same DB setup. 2 rely on external API calls. The other 3... not sure."),
                    ChatMessage("yuki", "8 ticking time bombs in our pipeline. How long to fix all of them?"),
                    ChatMessage("omar", "The database ones might be connection pool exhaustion. I've seen that before.")
                ),
                reminderText = "8 flaky tests identified. Multiple root causes suspected.",
                leftChoice = ChaosChoice("Quarantine all 8 into a separate suite. Run nightly, not on every PR. That gives us a reliable PR pipeline.", 5, -5, 10, 10),
                rightChoice = ChaosChoice("Fix the 3 DB tests first — clear hypothesis. Mock the API calls. That fixes 5 of 8.", 10, 5, -10, -10),
                qaInsightLeft = "Quarantining restores pipeline trust immediately. But quarantined tests tend to be forgotten forever.",
                qaInsightRight = "Fixing root causes is the right long-term play. But it takes time — and the release train doesn't wait."
            ),
            ChaosRound(
                title = "The Coverage Debate",
                messages = listOf(
                    ChatMessage("yuki", "If we quarantine those tests, what's our actual coverage? Are we safe to release?"),
                    ChatMessage("max", "Those 8 tests cover payment processing and user auth. Removing them drops critical path coverage from 85% to 67%."),
                    ChatMessage("omar", "67% on critical paths is... not great.")
                ),
                reminderText = "Quarantining flaky tests would drop critical path coverage to 67%.",
                leftChoice = ChaosChoice("67% is too low for payment and auth. Write simpler replacement tests before quarantining.", 15, -5, -15, -15),
                rightChoice = ChaosChoice("67% plus manual smoke testing covers us. I'll add manual checks to the release checklist.", -5, 5, 10, 5),
                qaInsightLeft = "Maintaining coverage is crucial, but writing new tests while the pipeline is broken is doing two jobs at once.",
                qaInsightRight = "Manual testing fills gaps but doesn't scale and introduces human error. It's a bridge, not a destination."
            ),
            ChaosRound(
                title = "The Pressure Builds",
                messages = listOf(
                    ChatMessage("yuki", "Release is blocked. Marketing has the launch email drafted. App Store listing updated. We NEED a green build by tomorrow."),
                    ChatMessage("max", "I can force-merge by skipping the pipeline check. We've done it before for hotfixes."),
                    ChatMessage("omar", "If we skip the pipeline, we're deploying with no automated testing. Big risk.")
                ),
                reminderText = "Release is blocked. Someone suggests skipping CI entirely.",
                leftChoice = ChaosChoice("No pipeline skip. Let me run a focused test suite on the release branch manually.", 10, -5, -10, -10),
                rightChoice = ChaosChoice("Skip the flaky tests only — not the whole pipeline. Mark them as allowed-to-fail.", -5, 10, 5, 10),
                qaInsightLeft = "Refusing to skip CI shows backbone. But \"I'll test manually\" is a promise — make sure you can deliver in time.",
                qaInsightRight = "Allowed-to-fail is pragmatic middle ground. But it normalizes ignoring test failures — a slippery slope."
            ),
            ChaosRound(
                title = "The Root Cause",
                messages = listOf(
                    ChatMessage("omar", "Found it. CI runners were updated to a new Docker image. Database client version changed. Connection timeout defaults are different."),
                    ChatMessage("max", "So it IS an infra issue! I knew the tests were fine!"),
                    ChatMessage("yuki", "Can we just roll back the Docker image?")
                ),
                reminderText = "Root cause found. Infrastructure change caused flakiness. Quick fix or proper fix?",
                leftChoice = ChaosChoice("Roll back the Docker image for now. Then properly update tests to handle new connection settings.", -5, 10, 15, 10),
                rightChoice = ChaosChoice("Update test configurations to match the new Docker image. Rolling back infra is a temporary band-aid.", 15, -10, -10, -15),
                qaInsightLeft = "Rolling back infra is fast and safe. But you'll face the same issue next time the Docker image updates.",
                qaInsightRight = "Updating configs fixes root cause but risks new issues right before release. Timing matters."
            ),
            ChaosRound(
                title = "The Process Fix",
                messages = listOf(
                    ChatMessage("yuki", "Pipeline is green! We can release. But I never want to go through this again."),
                    ChatMessage("max", "We should pin Docker image versions. Only update intentionally, not automatically."),
                    ChatMessage("omar", "Pinning works but we fall behind on security patches. What if we add a staging CI step on new images first?")
                ),
                reminderText = "Pipeline is fixed. Prevent this from happening again or move on?",
                leftChoice = ChaosChoice("Omar's staging CI idea is solid. Weekly pipeline that runs tests against latest images. Breakage shows up early.", 10, 5, -10, -10),
                rightChoice = ChaosChoice("Pin the versions and ship. Discuss staging CI in the next sprint retro. Release first.", -5, 5, 15, 10),
                qaInsightLeft = "Proactive infrastructure testing prevents future crises. Best time to build it is right after you've felt the pain.",
                qaInsightRight = "Shipping first is pragmatic. But \"we'll discuss it next sprint\" often means \"we'll discuss it never.\" Create the ticket NOW."
            )
        ),
        resolvedEnding = "The pipeline is green, the release shipped on time, and the team has a plan to prevent flaky test crises. Max and Omar stopped blaming each other and started a shared \"CI Health\" dashboard. Yuki added a release checklist item: \"Verify CI runner versions haven't changed.\" You proved that QA isn't just about finding bugs — it's about keeping the whole delivery pipeline healthy.",
        firedEndings = mapOf(
            "quality_0" to "You added retry logic, skipped failing tests, and let the pipeline pass with 67% coverage. The release crashed on payment processing — the exact flow covered by the quarantined tests. \"We literally had tests for this,\" Max said. \"We just turned them off.\"",
            "quality_100" to "You refused to release until all 8 tests were fixed, coverage was 85%, and staging CI was validated. That took 3 weeks. The marketing launch email was sent three times with new dates. Yuki's report: \"QA standards are blocking all releases.\"",
            "devTrust_0" to "You blamed Max for bad tests, questioned Omar's infrastructure, and rejected every solution. Max stopped maintaining the suite: \"If QA doesn't trust my tests, why should I write them?\" Flaky tests went from 8 to 40.",
            "devTrust_100" to "\"Max says tests are fine? Must be infra.\" You accepted every explanation without digging. The team developed a habit of hand-waving test failures. Six months later, nobody trusted or maintained the suite.",
            "pm_0" to "You insisted on replacement tests, staging CI, and no shortcuts. Release slipped 2 weeks. Yuki escalated: \"QA is treating a pipeline issue like a 6-month infrastructure project.\"",
            "pm_100" to "\"Skip the pipeline? Sure. Force-merge? Why not.\" You removed every guardrail. When the next release had a critical bug, the postmortem found: \"Pipeline was green because all failing tests were allowed-to-fail.\"",
            "deadline_0" to "\"Let me investigate one more thing\" became your catchphrase. The release window closed, then the next one. Marketing pulled the campaign. Yuki's postmortem invite was titled: \"Why we can't ship software.\"",
            "deadline_100" to "You force-merged everything, skipped all tests, shipped in 2 hours. The app crashed for 15% of users — a regression any of the 8 \"flaky\" tests would have caught. 1-star reviews poured in within minutes."
        )
    )

    // ── T2: API Breaking Change ─────────────────────────────────────

    private val T2_CHARACTERS = listOf(
        ChaosCharacter("felix", "Felix", "API Developer", "🔌"),
        ChaosCharacter("diana", "Diana", "Mobile Team Lead", "📱"),
        ChaosCharacter("sam", "Sam", "CTO", "🏛️")
    )

    val T2_API_BREAKING_CHANGE = ChaosScenario(
        id = "scenario_technical_002",
        title = "API Breaking Change",
        description = "Third-party payment API v2 is deprecated in 14 days. The new v3 has breaking changes. Zero downtime required.",
        category = "Technical",
        difficulty = 4,
        chatChannel = "#api-integrations",
        introText = "You got an email from a third-party payment provider: \"API v2 will be deprecated in 14 days.\" Your app still uses v2. The new v3 has breaking changes — different response formats, new required fields, and removed endpoints. Felix says migration is easy. Diana says the mobile apps need at least a week. Sam wants zero downtime. You have 14 days and zero margin for error.",
        characters = T2_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Deprecation Notice",
                messages = listOf(
                    ChatMessage("felix", "I read through v3 docs. Most endpoints are similar — just different field names. Backend update in 2-3 days."),
                    ChatMessage("diana", "Mobile apps parse API responses directly. Any field change means a new app release. Apple review alone is 5-7 days."),
                    ChatMessage("sam", "We cannot have payment downtime. What's the plan?")
                ),
                reminderText = "14-day deadline. Backend says 3 days, mobile says 7 for store review.",
                leftChoice = ChaosChoice("Build a compatibility layer on the backend that translates v3 responses to old format. Mobile doesn't need to change immediately.", 5, 10, 5, 10),
                rightChoice = ChaosChoice("Update everything at once — backend and mobile. Start both now, target day 10, leave 4 days buffer.", 10, -5, -5, -10),
                qaInsightLeft = "A compatibility layer decouples backend from mobile releases. But it's extra code that needs its own testing.",
                qaInsightRight = "Parallel work is fast but risky. If either track slips, there's no buffer. Synchronized releases are complex."
            ),
            ChaosRound(
                title = "The Hidden Breaking Change",
                messages = listOf(
                    ChatMessage("felix", "Bad news. v3 pagination is completely different. v2 uses offset/limit, v3 uses cursor-based. Transaction history relies on offset pagination."),
                    ChatMessage("diana", "That means mobile transaction history needs a full rewrite. Not just field mapping — actual logic changes.")
                ),
                reminderText = "Major breaking change discovered. Transaction history needs full rewrite.",
                leftChoice = ChaosChoice("Build cursor pagination adapter in backend too. Mobile gets old format, backend handles translation.", 10, 5, -10, -10),
                rightChoice = ChaosChoice("Transaction history can use v2 until deprecated. Focus on checkout — that's revenue-critical.", -5, 5, 10, 5),
                qaInsightLeft = "Backend adapters are elegant but double the API surface to test. Every translation layer is a potential bug factory.",
                qaInsightRight = "Prioritizing by business impact is smart. But v2 IS getting deprecated. You're moving the deadline, not removing it."
            ),
            ChaosRound(
                title = "The Testing Strategy",
                messages = listOf(
                    ChatMessage("sam", "What's the test plan? I need to know we won't break payments during migration."),
                    ChatMessage("felix", "I can set up shadow mode — send requests to both v2 and v3, compare responses. Mismatches trigger alerts."),
                    ChatMessage("diana", "Great for backend. But who's testing mobile flows end-to-end?")
                ),
                reminderText = "CTO wants a test plan. Shadow mode proposed for backend comparison.",
                leftChoice = ChaosChoice("Shadow mode for backend, plus I'll build an end-to-end test suite covering every payment flow on both v2 and v3.", 15, -5, -5, -15),
                rightChoice = ChaosChoice("Shadow mode is enough for backend. For mobile, I'll manually test critical payment flows on iOS and Android.", -5, 10, 5, 10),
                qaInsightLeft = "Parallel test suites give high confidence but take time to build. Building tests while migrating is racing two clocks.",
                qaInsightRight = "Manual testing is faster to start but doesn't scale. With 14 days of pressure, you'll likely only test happy paths."
            ),
            ChaosRound(
                title = "The Sandbox Problem",
                messages = listOf(
                    ChatMessage("felix", "The payment provider's v3 sandbox is broken. Test endpoints return 500 errors for half the calls. Support says 48-hour response time."),
                    ChatMessage("diana", "We can't test payments against a broken sandbox. What do we do?"),
                    ChatMessage("sam", "9 days left. Can't wait 48 hours for a vendor.")
                ),
                reminderText = "Third-party sandbox is broken. Can't test payment flows.",
                leftChoice = ChaosChoice("I'll build a mock server simulating v3 responses based on docs. Won't catch vendor bugs but tests our integration.", 5, 10, -5, -5),
                rightChoice = ChaosChoice("Test what works in sandbox. For broken endpoints, validate in production with small traffic percentage.", -10, -5, 10, 5),
                qaInsightLeft = "Mock servers test YOUR code, not the vendor's. Excellent for integration logic but can create false confidence.",
                qaInsightRight = "Testing in production is honest but risky. If 500 errors hit real customers, you've lost real money."
            ),
            ChaosRound(
                title = "The Rollback Plan",
                messages = listOf(
                    ChatMessage("sam", "Deploying in 3 days. What's the rollback plan if v3 fails?"),
                    ChatMessage("felix", "Feature flag to switch between v2 and v3. If v3 fails, flip the flag instantly."),
                    ChatMessage("diana", "Mobile can't feature-flag at runtime. Rolling back means another store submission.")
                ),
                reminderText = "Rollback easy for backend (feature flag) but hard for mobile (store re-submission).",
                leftChoice = ChaosChoice("Deploy backend v3 behind feature flag first. Test 48 hours in production. Only then submit mobile update.", 10, 5, -15, -10),
                rightChoice = ChaosChoice("Ship everything together. Feature flag covers backend. For mobile, keep v2 code and switch via remote config.", 5, 10, 5, -5),
                qaInsightLeft = "Staged rollouts reduce blast radius. But 48 hours eats into your 14-day deadline.",
                qaInsightRight = "Remote config gives a server-side kill switch. But test BOTH code paths, not just the happy path."
            ),
            ChaosRound(
                title = "Migration Day",
                messages = listOf(
                    ChatMessage("felix", "Feature flag ON. v3 handling 10% of production traffic. Error rate 0.5% — all from refund endpoint."),
                    ChatMessage("diana", "Refunds! Customers needing refunds are already upset."),
                    ChatMessage("sam", "Roll back everything or fix the refund endpoint and keep going?")
                ),
                reminderText = "v3 live for 10% traffic. Refund endpoint failing. Fix forward or roll back?",
                leftChoice = ChaosChoice("Roll back to v2. 3 days until deprecation. Fix the refund endpoint, retest, redeploy.", 10, -10, -15, -10),
                rightChoice = ChaosChoice("Disable refund endpoint on v3 only. Route refunds through v2 while Felix fixes it. Everything else stays on v3.", 5, 10, 10, 5),
                qaInsightLeft = "Full rollback is safest for customers. But 3 days to fix, retest, and redeploy is extremely tight.",
                qaInsightRight = "Partial routing is creative — keeps migration momentum while isolating the broken endpoint. But mixed traffic is complex."
            )
        ),
        resolvedEnding = "The API migration completed with 2 days to spare. The refund bug was a missing field mapping fixed in an hour. The feature flag let you gradually increase traffic from 10% to 100% with confidence. Sam told the board, \"We migrated our entire payment infrastructure with zero customer-facing downtime.\" Diana sent you a PR review comment: \"This adapter test suite is beautiful.\"",
        firedEndings = mapOf(
            "quality_0" to "You skipped shadow mode, skipped the mock server, and tested against the broken sandbox. 8% of payments failed silently after migration. \$23K in transactions were lost.",
            "quality_100" to "You built a mock server, shadow pipeline, end-to-end suite, and load test, then insisted on 7 days of parallel running. The 14-day deadline passed. v2 was deprecated. Payments stopped completely.",
            "devTrust_0" to "You rejected Felix's feature flag as \"too risky,\" rewrote Diana's mobile API client yourself, and demanded reviewing every line. Felix stopped contributing: \"If QA rewrites everything, why do you need developers?\"",
            "devTrust_100" to "\"Felix says 2 days? Sounds right.\" You accepted every estimate and shortcut. The migration deployed with 12 untested edge cases. 4 failed in production.",
            "pm_0" to "You insisted on 48-hour burn-in, full rollback drill, and zero-downtime migration — all within 14 days. Sam said, \"QA's requirements are more complex than the actual migration.\"",
            "pm_100" to "You agreed to ship without testing sandbox, without rollback plan, without staged rollout. When refund endpoint crashed, Sam asked \"Who approved this?\"",
            "deadline_0" to "Compatibility layer: 5 days. Test suite: 4 days. Staged rollout: 3 days. Day 14 arrived and you were \"almost ready.\" v2 deprecated. Payments went down for 6 hours.",
            "deadline_100" to "Same-day migration — skip shadow mode, skip staged rollout, flip the switch. Refund bug took down payments for 2 hours. Rollback took another hour. 3 hours of downtime on a \"zero-downtime\" migration."
        )
    )

    // ── T3: The Database Migration ──────────────────────────────────

    private val T3_CHARACTERS = listOf(
        ChaosCharacter("alex_dba", "Alex", "DBA / Data Engineer", "🗄️"),
        ChaosCharacter("mia", "Mia", "Product Owner", "📊"),
        ChaosCharacter("kev", "Kev", "Senior Developer", "👨‍💻")
    )

    val T3_THE_DATABASE_MIGRATION = ChaosScenario(
        id = "scenario_technical_003",
        title = "The Database Migration",
        description = "2 million user records need to move to a new schema. No maintenance window. If data gets corrupted, there's no undo.",
        category = "Technical",
        difficulty = 5,
        chatChannel = "#database-ops",
        introText = "The company is migrating from PostgreSQL to a new database schema. 2 million user records need to move. Alex has the migration script ready. Mia says the old schema is causing customer complaints daily. Kev is nervous because the app has to keep running during migration — no maintenance window allowed. You're the QA gatekeeper. If data gets corrupted, there's no undo.",
        characters = T3_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Migration Plan",
                messages = listOf(
                    ChatMessage("alex_dba", "Migration script ready. Tested with 100K records — 12 minutes. Full production should take about 4 hours."),
                    ChatMessage("mia", "Can we do this over the weekend? Lowest traffic."),
                    ChatMessage("kev", "App reads and writes constantly. Even weekend traffic could cause issues if migrating live. We need dual-write or a maintenance window.")
                ),
                reminderText = "2M records. No maintenance window. Dual-write or live migration?",
                leftChoice = ChaosChoice("Dual-write. Both schemas get writes during migration. Complex but safe for users.", 10, 5, -5, -10),
                rightChoice = ChaosChoice("Migrate during lowest traffic — Sunday 3 AM. Add read-only mode for write-heavy features.", 5, 10, 5, 5),
                qaInsightLeft = "Dual-write is gold standard for zero-downtime migrations. But testing it is twice the work.",
                qaInsightRight = "Low-traffic windows reduce risk. But \"lowest traffic\" isn't \"no traffic.\" Some users will be affected."
            ),
            ChaosRound(
                title = "The Data Validation",
                messages = listOf(
                    ChatMessage("alex_dba", "Ran the script on test copy. 99.7% migrated successfully. 300 records have encoding issues — special characters in user names."),
                    ChatMessage("kev", "300 out of 100K isn't bad. 0.3%. In production with 2M, that's about 6,000 users."),
                    ChatMessage("mia", "6,000 users with corrupted data is NOT acceptable. Those are real people.")
                ),
                reminderText = "0.3% of records will fail. That's ~6,000 real users.",
                leftChoice = ChaosChoice("Fix the encoding issue in the script first. Every record must migrate correctly — even edge cases.", 15, -5, -10, -15),
                rightChoice = ChaosChoice("Migrate the 99.7% now. Handle the 6,000 edge cases with a separate cleanup script after.", -10, 10, 10, 10),
                qaInsightLeft = "100% data integrity is the right goal. But \"fix every edge case first\" can turn a weekend into a month-long project.",
                qaInsightRight = "Shipping 99.7% is pragmatic. But \"cleanup script after\" has a way of becoming \"six months later.\""
            ),
            ChaosRound(
                title = "The Backup Debate",
                messages = listOf(
                    ChatMessage("alex_dba", "Full backup before migration. But restoring 2M records takes about 8 hours. If something goes wrong — 8 hours downtime."),
                    ChatMessage("kev", "What about incremental backups? Snapshot every 30 minutes. Faster restore."),
                    ChatMessage("mia", "8 hours of downtime is career-ending. Find a better way.")
                ),
                reminderText = "Full restore takes 8 hours. Need a faster rollback strategy.",
                leftChoice = ChaosChoice("Full backup plus incremental snapshots every 30 minutes. 30-minute rollback window instead of 8 hours.", 5, 5, -5, -10),
                rightChoice = ChaosChoice("Keep old schema running alongside new one for 48 hours after migration. Flip back instantly if anything breaks.", 10, 5, -5, -10),
                qaInsightLeft = "Incremental snapshots are industry best practice. Test the restore process, not just backups.",
                qaInsightRight = "Running both schemas is safest rollback. But maintaining and testing both code paths for 48 hours is exhausting."
            ),
            ChaosRound(
                title = "The Performance Issue",
                messages = listOf(
                    ChatMessage("kev", "Load test on new schema: reads are 3x faster — great. But writes are 2x slower due to new index structure."),
                    ChatMessage("alex_dba", "Indexes need tuning. I can fix it but it changes the migration script. That resets our testing."),
                    ChatMessage("mia", "How much will 2x slower writes affect users?")
                ),
                reminderText = "New schema: 3x faster reads but 2x slower writes. Fix means retesting.",
                leftChoice = ChaosChoice("2x slower writes are noticeable on checkout. Fix the indexes even if it means retesting.", 10, -10, -10, -15),
                rightChoice = ChaosChoice("Monitor writes post-migration. If users complain, tune then. 3x read improvement is the real win.", -10, 10, 10, 10),
                qaInsightLeft = "Catching performance regressions before production is what load testing is for. Fix now, not after complaints.",
                qaInsightRight = "Shipping a net improvement is pragmatic if reads outnumber writes. Make sure you have monitoring to detect write bottlenecks."
            ),
            ChaosRound(
                title = "The Migration Run",
                messages = listOf(
                    ChatMessage("alex_dba", "Migration running. 1.2M records done. But... 47 records have NULL email values. They weren't NULL before."),
                    ChatMessage("kev", "Race condition with dual-write. If a user updates email during migration, new write might overwrite with NULL."),
                    ChatMessage("mia", "Are we losing customer data RIGHT NOW?")
                ),
                reminderText = "Data corruption detected mid-migration. 47 NULL emails and growing.",
                leftChoice = ChaosChoice("Stop the migration immediately. 47 NULLs means active data corruption. Fix before resuming.", 15, -10, -10, -15),
                rightChoice = ChaosChoice("NULLs are from the race condition — add a NULL check to dual-write before the next batch. Don't restart.", -5, 10, 5, 10),
                qaInsightLeft = "Stopping a running migration is scary but sometimes necessary. 47 NULLs now could be 4,700 when it finishes.",
                qaInsightRight = "Hot-patching during migration is risky but avoids restarting. Test the fix on a small batch BEFORE applying to production."
            ),
            ChaosRound(
                title = "The Verification",
                messages = listOf(
                    ChatMessage("alex_dba", "Migration complete. 1,998,412 records migrated. 1,588 in cleanup queue. All NULL emails patched."),
                    ChatMessage("mia", "How do we know everything is correct? 2 million records is a lot."),
                    ChatMessage("kev", "I can write a checksum comparison — hash every record old vs new, compare. About 2 hours.")
                ),
                reminderText = "Migration complete. How do you verify 2 million records?",
                leftChoice = ChaosChoice("Run the full checksum comparison. 2 hours is worth it. Not flipping traffic until checksums match.", 10, -5, -10, -10),
                rightChoice = ChaosChoice("Spot-check 1,000 random records across segments. If they match, we're confident. Full checksum overnight.", -5, 5, 15, 10),
                qaInsightLeft = "Full checksum is the only way to guarantee data integrity. For user data, \"probably fine\" isn't acceptable.",
                qaInsightRight = "Statistical sampling is valid. 1,000 random records gives high confidence. But even 0.01% errors means 200 users."
            )
        ),
        resolvedEnding = "2 million records migrated. Zero data loss. The NULL email bug was caught and fixed mid-flight. The new schema runs 3x faster on reads and — after index tuning — writes are back to normal too. Customer complaints dropped 60% the next week. Alex sent you a message: \"I've done 15 database migrations. This is the first one where QA actually understood what we were doing.\" Mia put \"successful zero-downtime migration\" in the quarterly investor report.",
        firedEndings = mapOf(
            "quality_0" to "You spot-checked 50 records, said \"looks good,\" and approved. Three days later, 4,200 users couldn't log in — emails corrupted during migration. Support queue hit 500.",
            "quality_100" to "You demanded full checksum, record-by-record audit, third-party review, and 2-week parallel run. Migration took 6 weeks. The old schema caused 3 more outages during that time.",
            "devTrust_0" to "You rewrote Alex's migration script, questioned Kev's dual-write, and demanded personal verification of every batch. Alex: \"I have 12 years of DBA experience and QA is rewriting my SQL.\" He transferred teams.",
            "devTrust_100" to "\"Alex tested it? Great. Kev says dual-write is fine? Ship it.\" The NULL email bug went unnoticed for a week. 1,200 users lost their email addresses permanently.",
            "pm_0" to "You blocked the migration three times — encoding, indexes, verification. Mia escalated: \"Every time we're about to migrate, QA finds one more thing. At this rate, we'll migrate in 2027.\"",
            "pm_100" to "\"Mia wants it done Sunday? Let's do Saturday.\" You said yes to every shortcut. Migration finished fast. Data cleanup took 3 months.",
            "deadline_0" to "Encoding fix: 1 week. Index tuning: another week. Verification: 3 days. The \"weekend migration\" became a 3-week project. Every day on the old schema cost the company.",
            "deadline_100" to "One shot — no incremental, no dual-write, no staging. 4 hours flat. NULL email bug corrupted 4,700 records. Rollback took 8 hours. Total downtime: 12 hours on a Sunday."
        )
    )

    // ── T4: Security Breach Drill ───────────────────────────────────

    private val T4_CHARACTERS = listOf(
        ChaosCharacter("zara", "Zara", "Security Engineer", "🔒"),
        ChaosCharacter("leo", "Leo", "VP of Engineering", "🏛️"),
        ChaosCharacter("jake", "Jake", "Full-Stack Developer", "💻")
    )

    val T4_SECURITY_BREACH_DRILL = ChaosScenario(
        id = "scenario_technical_004",
        title = "Security Breach Drill",
        description = "Pen test found a SQL injection in production. It's been there 8 months. No evidence of exploitation — yet. You have 24 hours.",
        category = "Technical",
        difficulty = 5,
        chatChannel = "#security-incident",
        introText = "Zara from security just dropped a bomb in Slack: a penetration test found an SQL injection vulnerability in the user search API. It's been in production for 8 months. No evidence of exploitation — yet. Leo wants it fixed silently before anyone notices. Jake says it's a false positive. You have 24 hours before the pen test report goes to the board. The clock is ticking.",
        characters = T4_CHARACTERS,
        rounds = listOf(
            ChaosRound(
                title = "The Disclosure",
                messages = listOf(
                    ChatMessage("zara", "Pen test found SQL injection in /api/users/search. I confirmed it — you can extract the entire users table including hashed passwords. Critical severity."),
                    ChatMessage("jake", "I wrote that endpoint 8 months ago. It uses parameterized queries. Are you sure this isn't a false positive?"),
                    ChatMessage("leo", "Board meeting in 24 hours. If this is real, fix it before the report hits the CEO's desk.")
                ),
                reminderText = "Critical SQL injection found. Dev says false positive. VP wants it quiet.",
                leftChoice = ChaosChoice("Zara, share the exact exploit payload. Let's verify together with Jake before we react.", 5, 10, -5, -5),
                rightChoice = ChaosChoice("If Zara confirmed it, treat it as real. Start the fix now, verify the exploit later.", 10, -10, 10, 5),
                qaInsightLeft = "Verifying together builds trust and prevents false alarms. But verification takes time an attacker might use.",
                qaInsightRight = "Treating every security report as real until proven otherwise is safe. But skipping verification can lead to panic-driven fixes."
            ),
            ChaosRound(
                title = "The Scope Assessment",
                messages = listOf(
                    ChatMessage("jake", "Okay, I see it. The search endpoint has a dynamic query builder that bypasses the ORM. It was a \"temporary\" fix I added for a complex filter."),
                    ChatMessage("zara", "I scanned the codebase. 3 more endpoints use the same dynamic query builder. All likely vulnerable."),
                    ChatMessage("leo", "Four vulnerable endpoints?! How did this pass code review?")
                ),
                reminderText = "4 vulnerable endpoints found. Same unsafe pattern.",
                leftChoice = ChaosChoice("Fix all 4 endpoints. Patching one and leaving three open is pointless.", 10, 5, -15, -10),
                rightChoice = ChaosChoice("Fix search endpoint first — most exploitable. Ship that hotfix. Address the other 3 in follow-up.", -5, 5, 10, 5),
                qaInsightLeft = "Comprehensive fixes prevent partial security. But 4 endpoints takes 4x longer and 4x the testing.",
                qaInsightRight = "Highest-risk fix first is smart triage. But \"follow-up\" on security patches gets deprioritized once panic subsides."
            ),
            ChaosRound(
                title = "The GDPR Question",
                messages = listOf(
                    ChatMessage("zara", "I checked access logs. No evidence of exploitation — but logs only go back 30 days. Vulnerability existed 8 months."),
                    ChatMessage("leo", "Can't prove nobody exploited it. Do we need to notify customers? GDPR says 72 hours if there's a breach."),
                    ChatMessage("jake", "There's no breach! No evidence of data access. Notifying would be a PR disaster for nothing.")
                ),
                reminderText = "No evidence of exploit, but 5 months of logs missing. GDPR notification?",
                leftChoice = ChaosChoice("No evidence isn't no breach. Consult legal about GDPR. Prepare notification just in case.", 10, -5, -15, -5),
                rightChoice = ChaosChoice("Fix the vulnerability first. Assess notification obligations after we've secured the system.", -5, 10, 5, 5),
                qaInsightLeft = "\"Better safe than sorry\" with GDPR is expensive but correct. Fines for non-notification: up to 4% of global revenue.",
                qaInsightRight = "Fixing the vulnerability IS the priority. But don't let \"we'll assess after\" become \"we never assessed.\""
            ),
            ChaosRound(
                title = "The Fix Review",
                messages = listOf(
                    ChatMessage("jake", "Fix ready. Replaced all dynamic queries with parameterized ORM queries. But search logic changed — complex filter works differently now."),
                    ChatMessage("zara", "I need to re-run the pen test. About 3 hours."),
                    ChatMessage("leo", "12 hours until board meeting. 3 hours pen test, 2 hours deploy. 7 hours buffer.")
                ),
                reminderText = "Fix changes search logic. Pen test rerun takes 3 hours. 12 hours until board.",
                leftChoice = ChaosChoice("I need to regression test search too. Logic changed — can't break functionality while fixing security.", 15, -10, -5, -15),
                rightChoice = ChaosChoice("Zara's pen test covers security. Search is non-critical — functional regressions can be fixed after the patch.", -10, 10, 5, 10),
                qaInsightLeft = "Security fixes that break functionality create new problems. Broken search draws attention to the \"quiet\" fix.",
                qaInsightRight = "Prioritizing security over functionality makes sense in crisis. But if search breaks, users will investigate why."
            ),
            ChaosRound(
                title = "The Second Vulnerability",
                messages = listOf(
                    ChatMessage("zara", "Pen test passed. All 4 endpoints clean. But I found something else — password hashing uses SHA-256 without salting."),
                    ChatMessage("jake", "That's separate! Can't fix password hashing in a hotfix — requires migrating every user's password."),
                    ChatMessage("leo", "Is the SHA-256 thing in the pen test report too?")
                ),
                reminderText = "New vulnerability found. Separate issue but same pen test report.",
                leftChoice = ChaosChoice("Disclose both to the board. Fixing one and hiding the other undermines trust if it comes out later.", 10, -5, -15, -5),
                rightChoice = ChaosChoice("Hashing is low severity — no one has hashed passwords unless they exploit the SQLi, which we just fixed. Next quarter.", -5, 10, 15, 5),
                qaInsightLeft = "Full disclosure builds credibility. Boards appreciate teams that surface problems proactively.",
                qaInsightRight = "Prioritization is legitimate. But \"next quarter\" for security often means \"never.\" Create a ticket with a hard deadline."
            ),
            ChaosRound(
                title = "The Board Prep",
                messages = listOf(
                    ChatMessage("leo", "Hotfix deployed. Board meeting in 3 hours. How should we frame this?"),
                    ChatMessage("zara", "Honestly: found critical vulnerability, fixed within 24 hours, implementing process changes to prevent recurrence."),
                    ChatMessage("jake", "Can we... not mention the 8 months part? \"Found and fixed\" sounds better than \"sat in production 8 months.\"")
                ),
                reminderText = "Board meeting in 3 hours. How transparent should the team be?",
                leftChoice = ChaosChoice("Full transparency. Include the 8 months. Propose quarterly security audits to show systemic action.", 10, -5, -15, 5),
                rightChoice = ChaosChoice("Focus on response: found, confirmed, fixed in 24 hours. The 8 months is a process issue for the retro, not the boardroom.", -5, 5, 15, 5),
                qaInsightLeft = "Boards respect teams that own mistakes. Hiding the timeline and getting caught later is 10x worse.",
                qaInsightRight = "Framing matters. The board cares about response capability, not blame. But omitting facts is a slippery slope."
            )
        ),
        resolvedEnding = "The SQL injection was patched across all 4 endpoints. The pen test re-run was clean. The board heard the truth — vulnerability existed 8 months, fixed in 24 hours, and the team proposed quarterly security audits. The CEO said, \"I'm more impressed by how you handled this than I am concerned about how it happened.\" Jake implemented a pre-commit hook that flags dynamic query patterns. Zara said, \"This is the first time a QA person actually understood the security implications. You asked the right questions.\"",
        firedEndings = mapOf(
            "quality_0" to "You approved the fix without regression testing and skipped the pen test rerun. The hotfix introduced a different injection vector. Zara found it the day after the board meeting. CEO's email: \"I thought you said this was fixed.\"",
            "quality_100" to "You demanded a full audit of all 200+ endpoints before deploying. The SQLi sat in production 2 more weeks. A real attacker found it. Breach notification went to 50,000 users.",
            "devTrust_0" to "You blamed Jake publicly, forwarded his \"temporary fix\" comment to Leo, and demanded auditing all his code. Jake submitted his resignation that Friday.",
            "devTrust_100" to "\"Jake says false positive? Maybe Zara's test was wrong.\" You sided with dev over security. The vulnerability stayed 3 more months until a real attacker exploited it. 12,000 user records extracted.",
            "pm_0" to "You insisted on GDPR notification, disclosed both vulnerabilities, demanded 2-week code freeze. Leo: \"QA turned a 24-hour fix into a company-wide crisis.\"",
            "pm_100" to "You helped craft a presentation that minimized the vulnerability, omitted the timeline, and called hashing \"minor.\" Two months later, a security researcher published both on their blog.",
            "deadline_0" to "Full regression: 6 hours. Pen test: 3 hours. Legal review: 2 hours. Stakeholder alignment: 3 hours. Board meeting happened without the fix. Leo presented it as \"in progress.\"",
            "deadline_100" to "Fix committed in 2 hours, skipped pen test, deployed directly. Typo in SQL parameter binding. Search returned empty results for 45 minutes. \"Quiet fix\" became the loudest incident of the quarter."
        )
    )
}
