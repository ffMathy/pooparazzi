# WatchTime · moving a feed's time

✅ **Holds.** After tapping the time on Logged, Time reads "Feed" over "8:25 PM", the feed's time, with −5m, +5m and Done. +5m is read as "button, disabled", and tapping it after the first half second left the time at 8:25 PM. With the clock held inside the first half second, taps on −5m and +5m were both ignored; Done was not tapped in that window.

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

- a food feed logged on the watch at 8:25 PM, with the phone out of reach and the clock held at 0.85 s a step

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 952,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 952,712">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 299,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 299,324">

**The screen it ended on**, after: click at 299,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
