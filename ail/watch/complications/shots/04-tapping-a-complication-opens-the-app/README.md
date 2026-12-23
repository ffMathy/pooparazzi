# WatchComplications · tapping a complication opens the app

✅ **Holds.** The app was left on Feed type; after tapping "Asleep or awake" on the face it opened on Main: the title "Asleep 1m", the Feed row, the Diaper row and the "Woke up" edge button. The sleep is still running ("Asleep, 1 minute, since 11:26 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping a complication opens the app
Given a sleep started on the watch a moment ago, and the app left on Feed type
When the parent taps "Asleep or awake"
Then the app opens on Main, with the sleep running
```

**Test data**

- a sleep running on the watch since 11:26 PM
- a food feed and a pee diaper logged at 11:25 PM, already there from earlier

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 226,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 226,527">

3. after: click at 226,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 226,271">

4. after: click at 225,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 225,712">

**The screen it ended on**, after: click at 141,394

<img src="final.png" width="512" alt="tapping a complication opens the app: the final screen">
