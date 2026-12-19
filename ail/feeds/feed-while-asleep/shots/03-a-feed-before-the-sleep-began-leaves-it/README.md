# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time on the Feed sheet, which was nudged to 11:41 AM (before the sleep's 11:44 AM start), Home still shows the Lamp reading "Asleep" for 23m since 11:44 AM, its start. The sleep button still reads "Woke up", and TalkBack reads "Woke up, end sleep · Asleep since 11:44 AM". The sleep was not ended.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 11:44 AM, still running
- a feed logged with Just the time at 11:41 AM, nudged back before the sleep's start

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 196,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 196,347">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
