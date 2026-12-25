# WatchTime · turning the crown on logged opens time

✅ **Holds.** Logged read "Diaper at 4:13 AM"; after turning the crown on it, Time opened reading "Diaper" over "4:13 AM", the diaper's time, with −5m, +5m and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a plain diaper change logged on the watch at 4:13 AM, just before turning the crown
- an earlier plain diaper change logged on the same new watch, whose Logged closed before the crown was turned

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 227,497<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,497">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after scroll down at 227,345">

8. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after scroll down at 227,345">

9. 👁 watched, click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 840,712">

10. after: scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,345">

11. after: click at 227,376<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,376">

12. after: click at 227,497<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,497">

13. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after scroll down at 227,345">

14. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after scroll down at 227,345">

15. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after scroll down at 227,345">

16. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after scroll down at 227,345">

17. 👁 watched, 2.6 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after scroll down at 227,345">

18. 👁 watched, 3.1 s after scroll down at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
