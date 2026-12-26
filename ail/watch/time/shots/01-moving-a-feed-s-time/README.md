# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 7:01 PM", past its first second) opened Time, reading "Feed" over "7:01 PM" with −5m, +5m and Done. With the clock held at 0.3 s a step, −5m, +5m and Done were all disabled when Time appeared, and a tap on −5m then changed nothing. After the half second −5m and Done became enabled while +5m stayed "button, disabled", and tapping +5m left the time at "Feed" 7:01 PM.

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

- a food feed logged on the watch at 7:01 PM, its time not moved
- the test clock set to 0.3 s a step, to see the first half second

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.4 s after click at 950,712">

9. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.7 s after click at 950,712">

10. 👁 watched, 1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1 s after click at 950,712">

11. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 950,712">

12. 👁 watched, click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 840,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 75,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 227,382<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,382">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

**The screen it ended on**, after: click at 299,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
