# WakeUp · undoing a cancelled sleep

✅ **Holds.** After tapping Undo on the "Sleep cancelled" / "Slept &lt;1m" receipt, the receipt closed, the notice read "Undone", the Lamp reads "Asleep" 1m since 8:10 PM (the sleep's original start, not a new one at the time of Undo), and the sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a sleep started at 8:10 PM and ended within a minute with Woke up, so it was cancelled

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 264,589<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 264,589">

3. 👁 watched, 1.1 s after click at 264,589<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 264,589">

4. 👁 watched, 1.6 s after click at 264,589<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 264,589">

5. 👁 watched, 2.1 s after click at 264,589<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 264,589">

6. 👁 watched, 2.6 s after click at 264,589<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 264,589">

7. 👁 watched, 3.1 s after click at 264,589<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 264,589">

**The screen it ended on**, after: click at 264,589

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
