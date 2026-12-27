# ReviewDue

When the phone asks for a rating: only once the app is in real use, and never
again once the parent rated, said "Don't ask again", or said "Not now" twice.

```ail
node ReviewDue : fn   level: 3-system
  why   The prompt needs three days of real logging, which no check can make through
        the screen in real time; as a rule with examples, all of it is checked, in
        seconds.   <- ReviewPrompt
  what
    MIN_DAYS: integer = 3
    MIN_ENTRIES: integer = 15
    MIN_LOG_DAYS: integer = 3
    ASK_AGAIN_DAYS: integer = 30
    MAX_ASKS: integer = 2
    DAY_MILLIS: integer = 86400000
    type ReviewMemory = { firstSeen: integer?, done: boolean, timesAsked: integer, askAgainAt: integer }
    type LoggedEntry = { start: integer, day: integer, deleted: boolean }
    reviewDue(memory: ReviewMemory, entries: list of LoggedEntry, now: integer) -> boolean
      — firstSeen (when Home was first shown on this phone; nothing before that), askAgainAt (0 for none), now and an
        entry's start are moments; day is the entry's local date, as days since 1970-01-01. True when all hold: firstSeen
        is set; not done; timesAsked under MAX_ASKS; now not before askAgainAt; now at least MIN_DAYS days after
        firstSeen; and the entries not deleted that start no earlier than a day before firstSeen and no later than now
        number at least MIN_ENTRIES, on at least MIN_LOG_DAYS different days
    askLater(memory: ReviewMemory, now: integer) -> ReviewMemory
      — the memory after "Not now" (or Back, or a tap outside): timesAsked one more, askAgainAt ASK_AGAIN_DAYS days after now
    examples
      reviewDue({ firstSeen: nothing, done: false, timesAsked: 0, askAgainAt: 0 }, [], 1000000000) => false
      reviewDue({ firstSeen: 0, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 176400000, day: 2, deleted: false }, { start: 180000000, day: 2, deleted: false }, { start: 183600000, day: 2, deleted: false }, { start: 187200000, day: 2, deleted: false }, { start: 190800000, day: 2, deleted: false }], 259200000) => true
      reviewDue({ firstSeen: 0, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 176400000, day: 2, deleted: false }, { start: 180000000, day: 2, deleted: false }, { start: 183600000, day: 2, deleted: false }, { start: 187200000, day: 2, deleted: false }, { start: 190800000, day: 2, deleted: false }], 259199999) => false
      reviewDue({ firstSeen: 0, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 176400000, day: 2, deleted: false }, { start: 180000000, day: 2, deleted: false }, { start: 183600000, day: 2, deleted: false }, { start: 187200000, day: 2, deleted: false }, { start: 190800000, day: 2, deleted: true }], 259200000) => false
      reviewDue({ firstSeen: 86400000, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 176400000, day: 2, deleted: false }, { start: 180000000, day: 2, deleted: false }, { start: 183600000, day: 2, deleted: false }, { start: 187200000, day: 2, deleted: false }, { start: 190800000, day: 2, deleted: false }], 345600000) => true
      reviewDue({ firstSeen: 90000001, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 176400000, day: 2, deleted: false }, { start: 180000000, day: 2, deleted: false }, { start: 183600000, day: 2, deleted: false }, { start: 187200000, day: 2, deleted: false }, { start: 190800000, day: 2, deleted: false }], 449600000) => false
      reviewDue({ firstSeen: 0, done: false, timesAsked: 0, askAgainAt: 0 }, [{ start: 3600000, day: 0, deleted: false }, { start: 7200000, day: 0, deleted: false }, { start: 10800000, day: 0, deleted: false }, { start: 14400000, day: 0, deleted: false }, { start: 18000000, day: 0, deleted: false }, { start: 21600000, day: 0, deleted: false }, { start: 25200000, day: 0, deleted: false }, { start: 28800000, day: 0, deleted: false }, { start: 90000000, day: 1, deleted: false }, { start: 93600000, day: 1, deleted: false }, { start: 97200000, day: 1, deleted: false }, { start: 100800000, day: 1, deleted: false }, { start: 104400000, day: 1, deleted: false }, { start: 108000000, day: 1, deleted: false }, { start: 111600000, day: 1, deleted: false }], 259200000) => false
      reviewDue({ firstSeen: 0, done: true, timesAsked: 0, askAgainAt: 0 }, [], 2592000000) => false
      reviewDue({ firstSeen: 0, done: false, timesAsked: 2, askAgainAt: 0 }, [], 2592000000) => false
      askLater({ firstSeen: 0, done: false, timesAsked: 0, askAgainAt: 0 }, 259200000) => { firstSeen: 0, done: false, timesAsked: 1, askAgainAt: 2851200000 }
  how
    decide only entries from a day before Home was first seen on count
      because only real use counts: imports and restored backups, older than that, do not (commit 35b61fe)
    decide "Not now" asks once more, 30 days later at the earliest; rating or "Don't ask again" never asks again
      because a parent who said no should be left alone (commit 35b61fe)
  sources
    app/src/main/kotlin/com/ffmathy/pooparazzi/phone/review/ReviewRule.kt
```
