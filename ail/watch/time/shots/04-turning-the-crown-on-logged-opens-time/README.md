# WatchTime · turning the crown on logged opens time

✅ **Holds.** With Logged showing "Diaper at 9:29 PM" for a plain diaper change just logged, turning the crown one step opened Time, which reads "Diaper" over "9:29 PM", the diaper's time, with −5m, +5m and Done below.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a new watch, just reset with New watch
- a plain diaper change logged at 9:29 PM with nothing checked, whose Logged closed before the crown was turned
- a second plain diaper change logged at 9:29 PM with the clock slowed to 0.85 s a step, on whose Logged the crown was turned

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 227,495<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,495">

6. 👁 watched, 0.6 s after click at 227,495<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,495">

7. 👁 watched, 1.1 s after click at 227,495<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,495">

8. after: click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,376">

9. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after scroll down at 227,345">

10. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after scroll down at 227,345">

11. 👁 watched, click at 841,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 841,712">

12. after: scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,345">

13. after: click at 227,376<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,376">

14. after: click at 227,495<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,495">

15. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after scroll down at 227,345">

16. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after scroll down at 227,345">

17. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
