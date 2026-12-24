# WatchTime · turning the crown on logged opens time

✅ **Holds.** Logged read "Diaper at 5:34 PM" for a plain diaper logged just now; after turning the crown, Time opened reading "Diaper" over "5:34 PM", the diaper's own time, with −5m, +5m and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a plain diaper change (nothing ticked) logged on the watch at 5:34 PM, with the Clock control set to 0.85 s a step
- an earlier plain diaper change logged at 5:33 PM, before the watch was reset with New watch

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 227,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,496">

5. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after scroll up at 227,345">

6. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after scroll up at 227,345">

7. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after scroll up at 227,345">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. after: scroll up at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll up at 227,345">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

13. after: wait 0.3 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.3 s">

14. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after scroll up at 227,345">

15. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after scroll up at 227,345">

16. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after scroll up at 227,345">

17. 👁 watched, 2.1 s after scroll up at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after scroll up at 227,345">

18. 👁 watched, 2.6 s after scroll up at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after scroll up at 227,345">

19. 👁 watched, 3.1 s after scroll up at 227,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after scroll up at 227,345">

**The screen it ended on**, after: scroll up at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
