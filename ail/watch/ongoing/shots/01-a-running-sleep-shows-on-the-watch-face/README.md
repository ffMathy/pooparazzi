# WatchOngoing · a running sleep shows on the watch face

✅ **Holds.** With the sleep started on the watch at 8:32, the watch face's Ongoing Activity read "Asleep 1m" at 8:33, the right count in clock minutes. After Woke up was tapped, the face shows only the time, its four complications and the Pooparazzi button: no "Asleep" Ongoing Activity is on the face or in the screen reader's list.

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

- a sleep started on the watch at 8:32 AM with no earlier logs, ended with Woke up about a minute later (the app said "Sleep cancelled, Slept 1m")

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 226,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 226,712">

5. after: click at 227,516<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,516">

6. after: click at 227,480<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,480">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="a running sleep shows on the watch face: the final screen">
