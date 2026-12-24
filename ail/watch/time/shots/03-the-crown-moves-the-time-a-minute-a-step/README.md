# WatchTime · the crown moves the time a minute a step

✅ **Holds.** After three crown steps anticlockwise Time read "Feed · −3m" over 10:29 PM; after one step clockwise it reads "Feed · −2m" over 10:30 PM, 2 minutes before the watch's clock of 10:32.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 10:32 PM, its Time opened from Logged and not yet confirmed with Done
- two earlier food feeds logged on the watch at about 10:31 PM and 10:32 PM, whose Logged closed before Time could be opened
- the test window's clock set to 0.85 s a step, so that Logged stayed open long enough to tap its time

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,271">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,484">

7. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,484">

8. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,484">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. 👁 watched, 0.4 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.4 s after click at 227,382">

11. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 227,382">

12. 👁 watched, click at 75,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 75,712">

13. after: click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,382">

14. after: click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,271">

15. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 227,484">

16. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 227,484">

17. after: click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,484">

18. after: click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,382">

19. after: click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 840,712">

20. after: click at 75,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 75,712">

21. after: click at 227,271<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,271">

22. after: click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,484">

23. after: click at 227,382<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,382">

24. after: wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
