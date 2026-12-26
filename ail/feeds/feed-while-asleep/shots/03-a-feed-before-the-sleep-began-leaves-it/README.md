# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the sheet nudged back 25 minutes, Home shows "Last fed 26m · 9:12 AM", before the sleep's start. The Lamp still reads "Asleep", 21m, since 9:17 AM (the sleep's start), and the sleep button reads "Woke up", so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a running sleep started 20 minutes ago (9:17 AM), logged with "sleep 20m to now"
- a time-only feed at 9:12 AM, from the Feed sheet opened at 9:37 and nudged back 25 minutes

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 195,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 195,348">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
