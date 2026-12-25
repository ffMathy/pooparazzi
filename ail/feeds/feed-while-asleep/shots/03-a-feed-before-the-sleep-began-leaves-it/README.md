# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the sheet nudged back 25 minutes (6:52 AM, before the sleep's 6:57 AM start), the feed is logged ("Last fed 26m · 6:52 AM") and the sleep keeps running: the Lamp reads "Asleep", 21m, since 6:57 AM, and the sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a running sleep started 20 minutes ago, at 6:57 AM (logged with "sleep 20m to now" at 7:17 AM)
- a time-only feed at 6:52 AM, nudged back 25 minutes from 7:17 AM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 195,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 195,348">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
