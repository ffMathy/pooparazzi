# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo, the notice reads "Undone" (watched screens 1–5; it is gone by screen 6, about 2 s later). The Lamp reads "Asleep" since 10:16 PM, the sleep's start 20 minutes before it was logged at 22:36; it now shows 21m because a minute has passed. The sleep button reads "Woke up" again.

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

- a sleep logged from Sat 19 Dec 22:16 (20 minutes before now, 22:36) and still running, on a freshly installed US phone; then ended with Woke up

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. 👁 watched, 0.5 s after click at 265,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 265,540">

5. 👁 watched, 0.9 s after click at 265,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 265,540">

6. 👁 watched, 1.3 s after click at 265,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 265,540">

7. 👁 watched, 1.7 s after click at 265,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 265,540">

8. 👁 watched, 2.1 s after click at 265,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 265,540">

9. 👁 watched, 2.5 s after click at 265,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.5 s after click at 265,540">

**The screen it ended on**, after: click at 265,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
