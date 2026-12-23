# WatchOngoing · a running sleep shows on the watch face

❌ **Does not hold.** The sleep started at 11:10 PM and the watch face now reads 11:11 PM, but the Ongoing Activity still says "Asleep &lt;1m", and it stayed so on all 5 screens watched over about 5 seconds. The scenario says it reads how long in clock minutes, with "Asleep &lt;1m" only within the start's minute, so at 11:11 PM it should read "Asleep 1m". The complications on the same face already say "Asleep 1m" and "Asleep 1 minute, since 11:10 PM". The last line (gone after Woke up) was not checked, as this one already fails.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a running sleep shows on the watch face
Given the notification permission allowed, and no week of logs to predict from
When the parent starts a sleep on the watch
Then the watch face's Ongoing Activity reads "Asleep" and how long in clock minutes ("Asleep <1m" within the start's minute)
And once the parent taps Woke up, the Ongoing Activity is gone
```

**Test data**

- a fresh watch (New watch) with nothing logged
- a sleep started on the watch at 11:10 PM, still running

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 225,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 225,712">

5. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 1 s">

6. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after wait 1 s">

7. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after wait 1 s">

8. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.1 s after wait 1 s">

9. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 5.1 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a running sleep shows on the watch face: the final screen">
