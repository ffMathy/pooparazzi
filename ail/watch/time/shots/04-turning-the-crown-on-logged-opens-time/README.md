# WatchTime · turning the crown on logged opens time

✅ **Holds.** With Logged showing "Diaper at 9:18 AM" for a plain diaper just logged, one turn of the crown opened Time, which reads "Diaper" over "9:18 AM", the diaper's time (spoken "Diaper, 9:18 AM"), with −5m, +5m and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a plain diaper change logged on the watch at 9:17 AM (first try, Logged closed before the crown was turned)
- a plain diaper change logged on the watch at 9:18 AM, with the clock set to 0.85 s a step, whose Logged the crown was turned on

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 227,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,497">

5. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after scroll up at 227,345">

6. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after scroll up at 227,345">

7. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after scroll up at 227,345">

8. 👁 watched, click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 841,712">

9. after: scroll up at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll up at 227,345">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. 👁 watched, 0.6 s after click at 227,497<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,497">

12. 👁 watched, scroll up at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, scroll up at 227,345">

13. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after scroll up at 227,345">

14. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after scroll up at 227,345">

15. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after scroll up at 227,345">

16. 👁 watched, 2.1 s after scroll up at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after scroll up at 227,345">

17. 👁 watched, 2.6 s after scroll up at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after scroll up at 227,345">

18. 👁 watched, 3.1 s after scroll up at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after scroll up at 227,345">

**The screen it ended on**, after: click at 227,497

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
