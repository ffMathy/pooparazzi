# WatchComplications · tapping a complication opens the app

✅ **Holds.** With the app left on Feed type and a sleep running, tapping "Asleep or awake" on the face opened the app on Main: the title reads "Asleep 1m", with the Feed row (2m), the Diaper row (1m) and the "Woke up" edge button (1m). The screen reader panel reads "Asleep, 1 minute, since 1:25 PM", so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping a complication opens the app
Given a sleep started on the watch a moment ago, and the app left on Feed type
When the parent taps "Asleep or awake"
Then the app opens on Main, with the sleep running
```

**Test data**

- a sleep running on the watch since 1:25 PM
- a food feed logged at 1:24 PM and a pee diaper logged at 1:25 PM, already there from earlier scenarios

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,528<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,528">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 226,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 226,712">

**The screen it ended on**, after: click at 141,394

<img src="final.png" width="512" alt="tapping a complication opens the app: the final screen">
