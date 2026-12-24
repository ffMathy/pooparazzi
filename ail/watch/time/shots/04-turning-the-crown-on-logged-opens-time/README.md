# WatchTime · turning the crown on logged opens time

✅ **Holds.** With Logged showing "Diaper at 10:34 PM" for a plain diaper change just logged, turning the crown one notch opened Time, which reads "Diaper" over "10:34 PM", the diaper's own time (screen reader: "Diaper, 10:34 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a new watch, just installed
- plain diaper changes logged on the watch at about 10:34 PM with nothing checked, the last one used for the check
- the simulator's clock slowed to 0.85 s a step, so Logged stayed open long enough to turn the crown

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 227,496<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,496">

6. 👁 watched, 0.5 s after click at 227,496<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,496">

7. 👁 watched, 0.9 s after click at 227,496<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,496">

8. 👁 watched, 1.3 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,496">

9. after: click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,376">

10. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after scroll down at 227,345">

11. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after scroll down at 227,345">

12. 👁 watched, click at 227,376<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,376">

13. after: scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 227,345">

14. after: click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,496">

15. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after scroll down at 227,345">

16. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after scroll down at 227,345">

17. 👁 watched, click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 840,712">

18. after: scroll down at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 227,345">

19. after: wait 0.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 0.5 s">

20. after: wait 0.3 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 0.3 s">

21. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after scroll down at 227,345">

22. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after scroll down at 227,345">

23. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after scroll down at 227,345">

24. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after scroll down at 227,345">

25. 👁 watched, 2.6 s after scroll down at 227,345<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after scroll down at 227,345">

26. 👁 watched, 3.1 s after scroll down at 227,345<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
