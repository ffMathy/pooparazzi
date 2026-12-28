# Notifications · notifications not allowed show nothing

✅ **Holds.** After Don't allow was tapped on the system's question for the first sleep, the shade showed "No notifications". The next sleep started at 10:07 PM with no permission question in 3 s of watching, and the shade still reads "No notifications" while it runs.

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

- a new US install with the first run skipped
- a first sleep started on Home at 10:06 PM, with Don't allow answered to the system's question, then ended with Woke up (Sleep cancelled)
- a second sleep started on Home at 10:07 PM, still running

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 159,422<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,422">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 234,648<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 234,648">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: click at 234,648<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 234,648">

13. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 160,641">

14. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 160,641">

15. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 160,641">

16. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 160,641">

17. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 160,641">

18. 👁 watched, click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 258,712">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="notifications not allowed show nothing: the final screen">
