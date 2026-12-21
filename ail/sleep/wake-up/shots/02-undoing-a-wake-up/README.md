# WakeUp · undoing a wake-up

✅ **Holds.** Right after tapping Undo on the Woke up receipt, the notice reads "Undone". The Lamp reads "Asleep 20m" since 6:08 PM, the sleep's start 20 minutes before now (6:28 PM), and the sleep button reads "Woke up". The screen reader agrees: "Asleep, 20 minutes, since 6:08 PM" and "Woke up, end sleep".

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

- a fresh US install with a sleep started 20 minutes ago (6:08 PM, now 6:28 PM), ended with Woke up

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,711">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. 👁 watched, 0.7 s after click at 263,539<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 263,539">

5. 👁 watched, 1.2 s after click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.2 s after click at 263,539">

6. 👁 watched, 1.7 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.7 s after click at 263,539">

7. 👁 watched, 2.2 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.2 s after click at 263,539">

8. 👁 watched, 2.7 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.7 s after click at 263,539">

9. 👁 watched, 3.2 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.2 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
