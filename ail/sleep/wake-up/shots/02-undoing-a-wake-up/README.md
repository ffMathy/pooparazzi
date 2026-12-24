# WakeUp · undoing a wake-up

✅ **Holds.** After Undo on the Woke up receipt, the notice read "Undone" (watched screens 1-5, about 2 s). The sleep runs again: the Lamp reads "Asleep", 21m, since 4:42 AM, its original start (logged as 20 minutes before 5:02 AM; the clock had moved on to 5:03 AM), and the sleep button reads "Woke up".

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

- a running sleep started at 4:42 AM, 20 minutes before the phone's time of 5:02 AM
- that sleep ended with Woke up at 5:03 AM, then undone from its receipt

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,641">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. 👁 watched, 0.5 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 264,540">

10. 👁 watched, 0.9 s after click at 264,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 264,540">

11. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 264,540">

12. 👁 watched, 1.7 s after click at 264,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.7 s after click at 264,540">

13. 👁 watched, 2.1 s after click at 264,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 264,540">

14. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.5 s after click at 264,540">

15. 👁 watched, 2.9 s after click at 264,540<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.9 s after click at 264,540">

16. 👁 watched, 3.3 s after click at 264,540<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.3 s after click at 264,540">

17. 👁 watched, 3.7 s after click at 264,540<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.7 s after click at 264,540">

18. 👁 watched, 4.1 s after click at 264,540<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
