# WatchTime · moving a feed's time

✅ **Holds.** Tapping "Food at 7:12 PM" on Logged opened Time, which reads "Feed" over "7:12 PM" with −5m, +5m and Done. When it appeared all the buttons were disabled, and a tap on −5m at once was ignored: it still reads "Feed" 7:12 PM with no offset. After the half second −5m and Done are enabled, while +5m stays "button, disabled"; an earlier tap on +5m changed nothing.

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

- a food feed logged just now on the watch, at 7:12 PM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. 👁 watched, 0.3 s after click at 227,358<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.3 s after click at 227,358">

7. 👁 watched, 0.6 s after click at 227,358<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,358">

8. 👁 watched, 0.8 s after click at 227,358<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.8 s after click at 227,358">

9. 👁 watched, click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 840,712">

10. after: click at 227,358<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,358">

11. after: click at 75,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 75,712">

12. after: click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 952,712">

13. after: click at 952,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 952,712">

14. after: click at 227,358<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,358">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
