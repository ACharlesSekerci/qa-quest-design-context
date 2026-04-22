# T3: "The Database Migration"

**Category:** Technical Chaos
**Difficulty:** 5 (Hard)
**Chat Channel:** #database-ops
**Tags:** database, migration, data-integrity, rollback

---

## Characters

| ID | Name | Role | Emoji |
|----|------|------|-------|
| alex | Alex | DBA / Data Engineer | 🗄️ |
| mia | Mia | Product Owner | 📊 |
| kev | Kev | Senior Developer | 👨‍💻 |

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

> The company is migrating from PostgreSQL to a new database schema. 2 million user records need to move. Alex has the migration script ready. Mia says the old schema is causing customer complaints daily. Kev is nervous because the app has to keep running during migration — no maintenance window allowed. You're the QA gatekeeper. If data gets corrupted, there's no undo.

---

## Round 1: The Migration Plan

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🗄️ | Migration script is ready. I tested it against a copy of production with 100K records. Took 12 minutes. Full production should take about 4 hours. |
| mia 📊 | Can we do this over the weekend? Lowest traffic. |
| kev 👨‍💻 | The app reads and writes to the DB constantly. Even weekend traffic could cause issues if we're migrating live. We need a dual-write strategy or a maintenance window. |

### Reminder
> 2M records to migrate. No maintenance window allowed. Dual-write or live migration?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need dual-write. Both old and new schemas get writes during migration. It's complex but safe for users." | "Run the migration during the lowest traffic window — Sunday 3 AM. Add read-only mode for write-heavy features during the migration." |
| Quality | +10 | +5 |
| Dev Trust | +5 | +10 |
| PM (King) | -5 | +5 |
| Deadline | -10 | +5 |

### QA Insight
> **LEFT:** Dual-write is the gold standard for zero-downtime migrations. But testing dual-write is twice the work — you need to verify both schemas stay in sync.
>
> **RIGHT:** Low-traffic windows reduce risk, and read-only mode is simpler than dual-write. But "lowest traffic" isn't "no traffic." Some users will be affected.

---

## Round 2: The Data Validation

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🗄️ | I ran the migration script on the test copy. 99.7% of records migrated successfully. 300 records have encoding issues — special characters in user names. |
| kev 👨‍💻 | 300 out of 100K isn't bad. That's 0.3%. In production with 2M records, that's about 6,000 users. |
| mia 📊 | 6,000 users with corrupted data is NOT acceptable. Those are real people with real accounts. |

### Reminder
> 0.3% of records will fail migration. That's ~6,000 real users.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "We need to fix the encoding issue in the migration script before we run it. Every record must migrate correctly — even the edge cases." | "Migrate the 99.7% now. Handle the 6,000 edge cases with a separate cleanup script after. Don't let the 0.3% block 99.7%." |
| Quality | +15 | -10 |
| Dev Trust | -5 | +10 |
| PM (King) | -10 | +10 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** 100% data integrity is the right goal. But "fix every edge case first" can turn a weekend migration into a month-long project.
>
> **RIGHT:** Shipping the 99.7% is pragmatic. But "separate cleanup script after" has a way of becoming "six months later." Those 6,000 users matter.

---

## Round 3: The Backup Debate

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🗄️ | I'll take a full backup before migration. But restoring 2M records takes about 8 hours. If something goes wrong, we'd have 8 hours of downtime during restore. |
| kev 👨‍💻 | What about incremental backups? We could snapshot every 30 minutes during migration. Faster restore. |
| mia 📊 | 8 hours of downtime is career-ending. Find a better way. |

### Reminder
> Full restore takes 8 hours. The team needs a faster rollback strategy.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Full backup plus incremental snapshots every 30 minutes. Yes, it's more complex but it gives us a 30-minute rollback window instead of 8 hours." | "Keep the old schema running alongside the new one for 48 hours after migration. If anything breaks, we flip back to the old schema instantly." |
| Quality | +5 | +10 |
| Dev Trust | +5 | +5 |
| PM (King) | -5 | -5 |
| Deadline | -10 | -10 |

### QA Insight
> **LEFT:** Incremental snapshots are industry best practice for large migrations. Make sure you test the restore process, not just the backup process.
>
> **RIGHT:** Running both schemas is the safest rollback plan. But it means maintaining and testing both code paths for 48 hours — which is exhausting for the team.

---

## Round 4: The Performance Issue

### Chat Messages

| Character | Message |
|-----------|---------|
| kev 👨‍💻 | I ran a load test against the new schema. Read queries are 3x faster — great. But write operations are 2x slower due to the new index structure. |
| alex 🗄️ | The indexes need tuning. I can fix it but it means changing the migration script. That resets our testing. |
| mia 📊 | How much will 2x slower writes affect users? |

### Reminder
> New schema reads are 3x faster but writes are 2x slower. Fix means retesting.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "2x slower writes will be noticeable on checkout and account updates. We need to fix the indexes even if it means retesting." | "Monitor writes post-migration. If users complain, tune indexes then. Reads are the bottleneck — 3x improvement is the real win." |
| Quality | +10 | -10 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +10 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Catching performance regressions before production is exactly what QA load testing is for. Fix it now, not after users complain.
>
> **RIGHT:** Shipping a net improvement (3x read, 2x slower write) is pragmatic if reads outnumber writes. But make sure you have the monitoring to detect if writes become a bottleneck.

---

## Round 5: The Migration Run

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🗄️ | Migration is running. 1.2 million records migrated so far. But I'm seeing something weird — 47 records have NULL values in the email field. They weren't NULL before. |
| kev 👨‍💻 | That could be a race condition with the dual-write. If a user updates their email during migration, the new write might overwrite with NULL. |
| mia 📊 | Are we losing customer data RIGHT NOW? |

### Reminder
> Data corruption detected mid-migration. 47 NULL email records and growing.

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Stop the migration immediately. 47 NULLs means there's an active data corruption bug. We need to fix it before resuming." | "The NULLs are from the race condition — add a NULL check to the dual-write before the next batch. Don't restart the whole migration." |
| Quality | +15 | -5 |
| Dev Trust | -10 | +10 |
| PM (King) | -10 | +5 |
| Deadline | -15 | +10 |

### QA Insight
> **LEFT:** Stopping a running migration is scary but sometimes necessary. 47 NULLs now could be 4,700 by the time it finishes. Data loss is permanent.
>
> **RIGHT:** Hot-patching during migration is risky but avoids restarting. Make sure the fix works on a test batch BEFORE applying it to production.

---

## Round 6: The Verification

### Chat Messages

| Character | Message |
|-----------|---------|
| alex 🗄️ | Migration complete. 1,998,412 records migrated. 1,588 records in the cleanup queue. All NULL emails have been patched. |
| mia 📊 | How do we know everything is correct? 2 million records is a lot to verify. |
| kev 👨‍💻 | I can write a checksum comparison — hash every record in old and new, compare. It'll take about 2 hours. |

### Reminder
> Migration complete. How do you verify 2 million records?

### Choices

| | LEFT | RIGHT |
|--|------|-------|
| **Your reply** | "Run the full checksum comparison. 2 hours of verification is worth it for 2 million records. We're not flipping traffic until checksums match." | "Spot-check 1,000 random records across different user segments. If those match, we're confident. Save the full checksum for overnight." |
| Quality | +10 | -5 |
| Dev Trust | -5 | +5 |
| PM (King) | -10 | +15 |
| Deadline | -10 | +10 |

### QA Insight
> **LEFT:** Full checksum verification is the only way to guarantee data integrity. For financial or user data, "probably fine" isn't acceptable.
>
> **RIGHT:** Statistical sampling is a valid testing technique. 1,000 random records gives high confidence. But "high confidence" isn't "certainty" — and for 2 million records, even 0.01% errors mean 200 users.

---

## Endings

### Chaos Resolved (all meters survived)

> 2 million records migrated. Zero data loss. The NULL email bug was caught and fixed mid-flight. The new schema runs 3x faster on reads and — after index tuning — writes are back to normal too. Customer complaints about slow loading dropped 60% the next week. Alex sent you a message: "I've done 15 database migrations. This is the first one where QA actually understood what we were doing." Mia put "successful zero-downtime migration" in the quarterly investor report.

### Fired Endings

| Meter | Direction | Ending |
|-------|-----------|--------|
| Quality | 0% | You spot-checked 50 records, said "looks good," and approved the cutover. Three days later, 4,200 users couldn't log in because their emails were corrupted during migration. The support ticket queue hit 500. Alex's migration script was fine — the data was verified by nobody. |
| Quality | 100% | You demanded a full checksum, a record-by-record audit, a third-party data integrity review, and a 2-week parallel-run period. The migration took 6 weeks instead of 1. The old schema caused 3 more outages during that time. Mia's status report: "QA perfectionism is costing us customers." |
| Dev Trust | 0% | You rewrote Alex's migration script, questioned Kev's dual-write implementation, and demanded to personally verify every batch. Alex said, "I have 12 years of DBA experience and QA is rewriting my SQL." He transferred to another team the next month. |
| Dev Trust | 100% | "Alex tested it? Great. Kev says dual-write is fine? Ship it." You deferred every technical decision. The NULL email bug went unnoticed for a week because nobody was doing independent verification. 1,200 users lost their email addresses permanently. |
| PM (King) | 0% | You blocked the migration three times — once for encoding, once for indexes, once for the verification process. Mia escalated to the VP: "Every time we're about to migrate, QA finds one more thing. At this rate, we'll migrate in 2027." |
| PM (King) | 100% | "Mia wants it done by Sunday? Let's do it Saturday." You said yes to every shortcut — skip the encoding fix, skip the index tuning, skip the full verification. The migration finished fast. The data cleanup took 3 months. |
| Deadline | 0% | The encoding fix took a week. The index tuning took another week. The full verification process took 3 days. The "weekend migration" became a 3-week project. Every day on the old schema cost the company in customer complaints and slow performance. |
| Deadline | 100% | You pushed to migrate in one shot — no incremental, no dual-write, no staging. The migration ran in 4 hours. The NULL email bug corrupted 4,700 records before anyone noticed. The rollback took 8 hours. Total downtime: 12 hours on a Sunday, with 4,700 users locked out of their accounts Monday morning. |

---

## Balance Verification

### All LEFT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 60 | 55 | 45 | 40 |
| R2 | 75 | 50 | 35 | 25 |
| R3 | 80 | 55 | 30 | 15 |
| R4 | 90 | 45 | 20 | **0** ☠️ |

**Result:** FIRED at Round 4. Deadline hits 0.

### All RIGHT → FIRED
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 55 | 55 |
| R2 | 45 | 70 | 65 | 65 |
| R3 | 55 | 75 | 60 | 55 |
| R4 | 45 | 85 | 70 | 65 |
| R5 | 40 | 95 | 75 | 75 |
| R6 | 35 | **100** ☠️ | 90 | 85 |

**Result:** FIRED at Round 6. DevTrust hits 100.

### Winning Path: R, L, R, R, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 55 | 55 |
| R2 | 70 | 55 | 45 | 40 |
| R3 | 80 | 60 | 40 | 30 |
| R4 | 70 | 70 | 50 | 40 |
| R5 | 85 | 60 | 40 | 25 |
| R6 | 80 | 65 | 55 | 35 |

**Result:** SURVIVED! Quality high at 80, Deadline low at 25 mid-game but recovered. Hard difficulty — very tight.

### Winning Path: R, R, L, R, L, R
| After | Quality | Dev Trust | PM | Deadline |
|-------|---------|-----------|-----|----------|
| R1 | 55 | 60 | 55 | 55 |
| R2 | 45 | 70 | 65 | 65 |
| R3 | 50 | 75 | 60 | 55 |
| R4 | 40 | 85 | 70 | 65 |
| R5 | 55 | 75 | 60 | 50 |
| R6 | 50 | 80 | 75 | 60 |

**Result:** SURVIVED! Balanced finish with comfortable margins.
