# WatchOngoing · a running sleep shows on the watch face

✅ **Holds.** After starting a sleep on the watch at 1:26 PM, the watch face's Ongoing Activity read "Asleep &lt;1m" within the start's minute. After tapping Woke up, the face at 1:27 PM shows no Ongoing Activity: only the time, the four complications and the Pooparazzi button, and the screen reader list has no "Asleep" entry.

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

- a fresh watch (New watch) with nothing logged, so no week of logs to predict from
- a sleep started on the watch at 1:26 PM and ended with Woke up at 1:27 PM (the app showed "Sleep cancelled / Slept 1m")

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 226,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 226,712">

5. after: click at 227,456<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,456">

6. after: click at 227,480<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,480">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="a running sleep shows on the watch face: the final screen">
