# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the Woke up receipt, the notice reads "Undone" from 0.6 s to 2.1 s, then gives way to Today. The Lamp reads "Asleep" 20m since 11:35 PM, which is the sleep's start 20 minutes before now (23:55), and the sleep button reads "Woke up" again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent taps Undo on its receipt
Then the notice reads "Undone"
And the sleep runs again: the Lamp reads "Asleep" since its start 20 minutes ago, and the sleep button "Woke up"
```

**Test data**

- a sleep logged as started 20 minutes ago (Sat 19 Dec 23:35, still running), then ended with Woke up

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 264,539<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 264,539">

3. 👁 watched, 1.1 s after click at 264,539<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 264,539">

4. 👁 watched, 1.6 s after click at 264,539<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 264,539">

5. 👁 watched, 2.1 s after click at 264,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 264,539">

6. 👁 watched, 2.6 s after click at 264,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 264,539">

7. 👁 watched, 3.1 s after click at 264,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 264,539">

**The screen it ended on**, after: click at 264,539

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
