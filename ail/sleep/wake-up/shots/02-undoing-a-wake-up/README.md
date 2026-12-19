# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo the receipt closed and the notice read "Undone". The Lamp reads "Asleep", 21 minutes, since 1:53 PM, the sleep's own start. The sleep button reads "Woke up". The Given's sleep is the one the earlier scenario started at 1:53 PM and ended at 2:14 PM, so it ran 21 minutes rather than 20.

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

- a sleep started at 1:53 PM and ended with Woke up at 2:14 PM (from the earlier scenario)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 264,540<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 264,540">

3. 👁 watched, 0.9 s after click at 264,540<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.9 s after click at 264,540">

4. 👁 watched, 1.4 s after click at 264,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.4 s after click at 264,540">

5. 👁 watched, 1.8 s after click at 264,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.8 s after click at 264,540">

6. 👁 watched, 2.2 s after click at 264,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 264,540">

7. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.5 s after click at 264,540">

8. 👁 watched, 2.9 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.9 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
