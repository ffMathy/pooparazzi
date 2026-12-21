# WakeUp · undoing a wake-up

✅ **Holds.** Right after Undo (watched screen 1) the notice reads "Undone". The Lamp reads "Asleep" 20m with "5:28 AM" as its start, 20 minutes before the 5:48 time now. The sleep button reads "Woke up", so the sleep runs again from its start.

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

- a US install with a sleep logged from 5:28 AM, 20 minutes before now (5:48 AM), ended with Woke up

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. 👁 watched, 0.5 s after click at 264,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 264,540">

5. 👁 watched, 1 s after click at 264,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1 s after click at 264,540">

6. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 264,540">

7. 👁 watched, 1.7 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 264,540">

8. 👁 watched, 2.2 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 264,540">

9. 👁 watched, 2.6 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
