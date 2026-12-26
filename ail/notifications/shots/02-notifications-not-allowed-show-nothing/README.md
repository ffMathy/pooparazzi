# Notifications · notifications not allowed show nothing

✅ **Holds.** After Don't allow, with the first sleep running, the shade read "No notifications". The next Start sleep showed only the "Sleep started 8:30 AM" sheet over Home reading "Asleep, just now"; no system permission question appeared during the 3 seconds watched or on the screen now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications not allowed show nothing
Given a new install, and a sleep started on Home
When the parent answers the system's question with Don't allow
Then the shade shows no notification
And the next sleep started does not ask again
```

**Test data**

- a new US install with the baby setup and intro skipped
- a first sleep started at 8:29 AM, with the system's notification question answered Don't allow, then ended with Woke up (sleep cancelled)
- a second sleep started at 8:30 AM

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,641">

8. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,641">

9. 👁 watched, click at 159,422<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,422">

10. 👁 watched, 1.1 s after click at 159,422<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,422">

11. 👁 watched, click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 233,647">

12. after: click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,641">

13. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 258,712">

14. 👁 watched, click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 53,712">

15. after: click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 258,712">

16. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 160,641">

17. 👁 watched, click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 233,647">

18. after: click at 160,641<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,641">

19. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 160,641">

20. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 160,641">

21. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="notifications not allowed show nothing: the final screen">
