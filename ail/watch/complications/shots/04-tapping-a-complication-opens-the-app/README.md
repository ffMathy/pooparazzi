# WatchComplications · tapping a complication opens the app

✅ **Holds.** Tapping "Asleep or awake" on the face opened the app on Main, not on Feed type where it was left: it shows the title line "Asleep &lt;1m", the Feed row, the Diaper row and the edge button "Woke up, just now". The sleep is still running, as the screen reader list says "Asleep, less than a minute, since 12:27 PM" and "Woke up, end sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping a complication opens the app
Given a sleep started on the watch a moment ago, and the app left on Feed type
When the parent taps "Asleep or awake"
Then the app opens on Main, with the sleep running
```

**Test data**

- a sleep started on the watch at 12:27 PM, still running
- a food feed and a pee logged at 12:26 PM, left from an earlier scenario
- the app left on Feed type before going to the face

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 226,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 226,527">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 225,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 225,712">

**The screen it ended on**, after: click at 141,394

<img src="final.png" width="512" alt="tapping a complication opens the app: the final screen">
