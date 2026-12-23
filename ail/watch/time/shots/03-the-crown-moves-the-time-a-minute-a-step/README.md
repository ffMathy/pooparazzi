# WatchTime · the crown moves the time a minute a step

✅ **Holds.** Time opened reading "Feed" over 10:24 PM, the feed's logged time. After three crown steps anticlockwise it read "Feed · −3m" over 10:21 PM, and after one step clockwise it reads "Feed · −2m" over 10:22 PM, 2 minutes before the feed was logged. The watch clock turned to 10:25 during the steps; the offset is counted from the time Time opened with.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a first food feed logged on the watch, whose Logged closed before its time could be tapped
- a second food feed logged on the watch at 10:24 PM, its time opened from Logged and moved with the crown to 10:22 PM (Done not tapped)
- the watch's clock set to step mode (0.85 s a step)

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,484">

6. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,484">

7. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,382">

14. after: click at 825,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 825,712">

15. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after scroll down at 227,400">

16. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after scroll down at 227,400">

17. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
