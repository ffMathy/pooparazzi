# WakeUp · undoing a wake-up

✅ **Holds.** Right after tapping Undo the notice "Undone" shows (watched screens 1–5, about two seconds, then Today returns). The Lamp reads "Asleep" since 1:51 AM, the original start (21m now that a minute has passed), and the sleep button reads "Woke up" again.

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

- a sleep logged as started 20 minutes ago (1:51 AM, now 2:11 AM), ended with Woke up

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. 👁 watched, 0.5 s after click at 263,539<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 263,539">

5. 👁 watched, 0.9 s after click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 263,539">

6. 👁 watched, 1.3 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 263,539">

7. 👁 watched, 1.7 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 263,539">

8. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 263,539">

9. 👁 watched, 2.5 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.5 s after click at 263,539">

10. 👁 watched, 2.9 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.9 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
