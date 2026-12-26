# WatchTime · the crown moves the time a minute a step

✅ **Holds.** After three crown steps anticlockwise Time read "Feed · −3m" over 1:03 AM. After one step clockwise it reads "Feed · −2m" over 1:04 AM, 2 minutes before the watch's clock at 1:06.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 1:05 AM, left as it was when its Logged closed before Time could be opened
- a food feed logged on the watch at 1:06 AM, with Time opened from its Logged
- the app's clock held at 0.85 s a step, so Logged stayed open long enough to tap its time

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,484">

4. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,484">

5. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. 👁 watched, 0.4 s after click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 227,382">

8. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 227,382">

9. 👁 watched, click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 840,712">

10. after: click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,382">

11. after: click at 75,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 75,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: wait 0.3 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.3 s">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
