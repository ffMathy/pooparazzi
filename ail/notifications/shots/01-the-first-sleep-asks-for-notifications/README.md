# Notifications · the first sleep asks for notifications

✅ **Holds.** On a new US install, tapping Start sleep made the system ask "Allow Pooparazzi to send you notifications?". After Allow, the shade shows "Asleep" over "&lt;1m · since 8:28 AM" while the phone read 8:28, then "1m · since 8:28 AM" at 8:29, with a "Woke up" button on the expanded notification.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the first sleep asks for notifications
Given a new install, where notifications have never been allowed
When the parent taps Start sleep
Then the system asks whether to allow the app's notifications
And when the parent allows them, the shade shows "Asleep" over how long in clock minutes ("<1m" within the start's minute) "· since" the sleep's start, with Woke up
```

**Test data**

- a new US install, with the baby setup and the welcome tour skipped
- a running sleep started at 8:28 AM with Start sleep on Home

**Steps** (19)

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

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,641">

10. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. after: click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,641">

13. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 258,712">

14. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 258,712">

15. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 258,712">

16. 👁 watched, click at 286,114<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 286,114">

17. 👁 watched, 0.6 s after click at 286,114<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 286,114">

18. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 286,114">

19. 👁 watched, 1.6 s after click at 286,114<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 286,114">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the first sleep asks for notifications: the final screen">
