# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged to 10:40 AM, before the sleep began at 10:44 AM, Home still shows the sleep running. The Lamp reads "Asleep", 22m, since 10:44 AM, which is the sleep's start, and the sleep button reads "Woke up" (TalkBack: "Woke up, end sleep · Asleep since 10:44 AM"). A "Couldn't save · Tap to retry" indicator is also showing under the title; the scenario doesn't mention it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 10:44 AM, about 20 minutes before the Feed sheet was opened
- a food feed logged with Just the time, nudged back 25 minutes to 10:40 AM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 196,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 196,347">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
