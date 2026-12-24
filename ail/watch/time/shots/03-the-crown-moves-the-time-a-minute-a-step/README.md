# WatchTime · the crown moves the time a minute a step

✅ **Holds.** Time opened reading "Feed" over 12:21 PM, the time the feed was logged. After three crown steps anticlockwise it read "Feed · −3m" over 12:18 PM. After one step clockwise it reads "Feed · −2m" over 12:19 PM, 2 minutes before the feed's time (spoken "Feed, 12:19 PM, 2 minutes earlier"). The watch clock shows 12:22 only because the minute turned during the steps.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 12:21 PM, its time opened from Logged and not saved with Done
- earlier food feeds logged on the watch while setting up, whose Logged screen closed before Time could be opened
- the simulator's clock set to "0.85 s a step" so Logged stayed open long enough to tap its time

**Steps** (19)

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

6. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,484">

7. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,484">

8. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,484">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,484">

12. after: click at 260,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 260,382">

13. after: click at 76,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 76,712">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. after: click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,271">

16. after: click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,484">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,382">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
