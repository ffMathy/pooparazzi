# WatchComplications · tapping a complication opens the app

✅ **Holds.** With the app left on Feed type and a sleep running, tapping "Asleep or awake" on the face opened the app on Main: the title reads "Asleep 1m", the Feed and Diaper rows show, and the edge button reads "Woke up 1m" (spoken "Asleep since 12:47 AM"), so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping a complication opens the app
Given a sleep started on the watch a moment ago, and the app left on Feed type
When the parent taps "Asleep or awake"
Then the app opens on Main, with the sleep running
```

**Test data**

- a sleep running on the watch since 12:47 AM, started in an earlier scenario
- a food feed and a pee diaper at 12:46 AM, left from an earlier scenario

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 226,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 226,527">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 226,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 226,712">

**The screen it ended on**, after: click at 141,394

<img src="final.png" width="512" alt="tapping a complication opens the app: the final screen">
