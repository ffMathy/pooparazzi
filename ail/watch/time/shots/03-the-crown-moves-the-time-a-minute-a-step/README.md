# WatchTime · the crown moves the time a minute a step

✅ **Holds.** After three crown steps anticlockwise Time read "Feed · −3m" over 3:06 PM; after one step clockwise it reads "Feed · −2m" over 3:07 PM, which is 2 minutes before the clock's 3:09.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 3:09 PM, with its time opened from Logged and not yet saved with Done
- an earlier food feed logged on the watch just before it, whose Logged closed before its time could be tapped

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,483">

5. 👁 watched, 0.6 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,483">

6. 👁 watched, 1.1 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,483">

7. 👁 watched, 1.6 s after click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,483">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,382">

13. after: scroll up at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 227,400">

14. after: click at 825,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
