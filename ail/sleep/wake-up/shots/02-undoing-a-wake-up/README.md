# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the "Woke up" receipt, the notice reads "Undone". On the same screen the Lamp reads "Asleep", 20m, since 8:58 AM (its start 20 minutes before 9:18 AM), and the sleep button reads "Woke up". The notice then went away and the sleep kept running.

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

- a running sleep that started 20 minutes ago (8:58 AM, with the phone's time at 9:18 AM), logged with "sleep 20m to now" on a new US install
- that sleep ended with Woke up at 9:18 AM (receipt: "Slept 20m"), then undone

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.5 s after click at 264,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 264,540">

5. 👁 watched, 0.9 s after click at 264,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 264,540">

6. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 264,540">

7. 👁 watched, 1.7 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 264,540">

8. 👁 watched, 2.1 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 264,540">

9. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.5 s after click at 264,540">

10. 👁 watched, 2.9 s after click at 264,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.9 s after click at 264,540">

11. 👁 watched, 3.3 s after click at 264,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.3 s after click at 264,540">

12. 👁 watched, 3.7 s after click at 264,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.7 s after click at 264,540">

13. 👁 watched, 4.1 s after click at 264,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
