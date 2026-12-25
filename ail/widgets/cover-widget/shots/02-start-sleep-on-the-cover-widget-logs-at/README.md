# CoverWidget · Start sleep on the cover widget logs at once

✅ **Holds.** After one tap on Start sleep, the 352 × 339 cover widget reads "Sleep started at 6:20 PM", matching the phone's time of 6:20 PM, with Undo beside it, and its sleep button now reads "Woke up" (&lt;1m). It logged at once, with no sheet opening.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Start sleep on the cover widget logs at once
Given a cover-screen widget at 352 × 339, with the baby awake
When the parent taps its Start sleep
Then it reads "Sleep started at" the time now, with Undo, and its sleep button "Woke up"
```

**Test data**

- a sleep started at 6:20 PM from the cover widget, still running

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 159,608<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 159,608">

3. 👁 watched, 2.1 s after click at 159,608<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 159,608">

4. 👁 watched, 3.1 s after click at 159,608<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 159,608">

5. 👁 watched, 4.1 s after click at 159,608<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 159,608">

**The screen it ended on**, after: click at 159,608

<img src="final.png" width="512" alt="Start sleep on the cover widget logs at once: the final screen">
