# Notifications · notifications not allowed show nothing

✅ **Holds.** After answering Don't allow, the shade showed "No notifications" while the sleep was running. Starting the next sleep did not bring up the system's permission question again, and the shade still reads "No notifications".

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

- a new US install with onboarding skipped
- a first sleep started on Home, with the notification question answered Don't allow, then ended with Woke up (sleep cancelled)
- a second sleep started on Home

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,422<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,422">

7. after: click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 258,712">

8. after: click at 53,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 53,712">

9. after: click at 234,648<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 234,648">

10. after: click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,641">

11. after: click at 234,648<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,648">

12. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,641">

13. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,641">

14. 👁 watched, click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 258,712">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="notifications not allowed show nothing: the final screen">
