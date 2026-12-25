# Notifications · the first sleep asks for notifications

❌ **Does not hold.** The system did ask about notifications after Start sleep, and once allowed the shade shows "Asleep", "since 6:20 PM" and Woke up. But the duration is not in clock minutes: with the phone's clock at 6:21 PM the notification still says "&lt;1m · since 6:20 PM", and it stayed so on every screen watched, while Home already said 1m. The spec says "&lt;1m" only within the start's minute (6:20), so at 6:21 PM it should say "1m · since 6:20 PM".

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

- a new install (New: US), onboarding skipped
- a sleep started on Home at 6:20 PM, with notifications allowed in the system's dialog

**Steps** (17)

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

9. 👁 watched, click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,378">

10. after: click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,641">

11. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 258,712">

12. 👁 watched, click at 286,114<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 286,114">

13. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 286,114">

14. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 286,114">

15. 👁 watched, wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, wait 1 s">

16. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after wait 1 s">

17. 👁 watched, 8.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 8.1 s after wait 1 s">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the first sleep asks for notifications: the final screen">
