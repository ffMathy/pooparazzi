# WakeUp · undoing a cancelled sleep

✅ **Holds.** After Undo on the 'Sleep cancelled' receipt, the notice reads "Undone". The Lamp reads "Asleep" since 10:00 PM, the sleep's original start, and the sleep button at the bottom reads "Woke up". The screen reader agrees: "Woke up, end sleep · Asleep since 10:00 PM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a sleep started at 10:00 PM (phone clock), ended with Woke up within a minute so it was cancelled

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. 👁 watched, 0.6 s after click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 288,22">

5. 👁 watched, 1.1 s after click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 288,22">

6. 👁 watched, 1.7 s after click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.7 s after click at 288,22">

7. 👁 watched, wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1 s">

8. after: click at 288,22<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,22">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: click at 917,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 917,712">

11. after: click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 233,647">

12. after: click at 917,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 917,712">

13. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 159,641">

14. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,641">

15. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 159,641">

16. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 159,641">

17. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 159,641">

18. 👁 watched, click at 264,588<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 264,588">

19. 👁 watched, 0.6 s after click at 264,588<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 264,588">

20. 👁 watched, 1.1 s after click at 264,588<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 264,588">

21. 👁 watched, 1.6 s after click at 264,588<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 264,588">

22. 👁 watched, 2.1 s after click at 264,588<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 264,588">

23. 👁 watched, 2.6 s after click at 264,588<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 264,588">

24. 👁 watched, 3.1 s after click at 264,588<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 264,588">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
