# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the "Woke up" receipt (1:46 AM · Slept 20m), the notice read "Undone", the Lamp read "Asleep" 21m since 1:26 AM (the sleep's original start, 20 minutes before the wake-up; the clock had since moved on to 1:47 AM), and the sleep button read "Woke up".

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

- a running sleep started at 1:26 AM, 20 minutes before the app's time of 1:46 AM
- that sleep ended with Woke up at 1:46 AM, then undone

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 0.4 s after click at 264,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after click at 264,540">

6. 👁 watched, 0.7 s after click at 264,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 264,540">

7. 👁 watched, 1 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 264,540">

8. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 264,540">

9. 👁 watched, 1.6 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 264,540">

10. 👁 watched, 1.9 s after click at 264,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.9 s after click at 264,540">

11. 👁 watched, 2.2 s after click at 264,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 264,540">

12. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.5 s after click at 264,540">

13. 👁 watched, 2.8 s after click at 264,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.8 s after click at 264,540">

14. 👁 watched, 3.1 s after click at 264,540<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
