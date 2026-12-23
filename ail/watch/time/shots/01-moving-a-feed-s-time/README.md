# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 9:02 PM", past its first second) opened Time, reading "Feed" over "9:02 PM", the feed's own time, with −5m, +5m and Done. Right after it opened, the screen reader listed all three buttons as "button, disabled", and a −5m tap made then was ignored: it still reads "Feed" 9:02 PM with no offset. Now −5m and Done are enabled, while +5m still reads "5 minutes later · button, disabled".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given Logged for a food feed logged just now, after its first second
When the parent taps its time
Then Time reads "Feed" over the feed's time, with −5m, +5m and Done
And +5m can't be tapped, as the time is now, and for half a second nothing can be tapped
```

**Test data**

- a food feed logged on the watch at 9:02 PM, its time left unmoved

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 250,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 250,382">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 695,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 695,712">

8. after: click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,712">

9. after: click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 825,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 250,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 250,382">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
