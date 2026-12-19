# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the Woke up receipt ("7:55 PM · Slept 21m"), the receipt closed and the notice read "Undone" (screen 2, gone after about two seconds as specified). The Lamp reads "Asleep" for 21 m since 7:34 PM, which is the sleep's original start. The sleep button reads "Woke up", so the sleep runs again.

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

- a sleep started at 7:34 PM and ended with Woke up at 7:55 PM (slept 21m)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 263,539<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 263,539">

3. 👁 watched, 0.9 s after click at 263,539<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.9 s after click at 263,539">

4. 👁 watched, 1.4 s after click at 263,539<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.4 s after click at 263,539">

5. 👁 watched, 1.7 s after click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.7 s after click at 263,539">

6. 👁 watched, 2.2 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 263,539">

7. 👁 watched, 2.5 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.5 s after click at 263,539">

8. 👁 watched, 3 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
