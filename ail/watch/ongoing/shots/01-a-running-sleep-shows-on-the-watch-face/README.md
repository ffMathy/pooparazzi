# WatchOngoing · a running sleep shows on the watch face

✅ **Holds.** After Start sleep was tapped on the watch at 12:28 PM, the watch face's Ongoing Activity read "Asleep &lt;1m" within the start's minute. After Woke up was tapped, Main went back to "Start sleep". The face at 12:29 PM shows only the time, the complications and the Pooparazzi button, with no Ongoing Activity on it or in the screen reader list.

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

- a sleep started on the watch at 12:28 PM and ended with Woke up about a minute later, with no other logs to predict from

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 227,517<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,517">

6. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,490">

7. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,490">

8. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,490">

9. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 227,490">

10. after: click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,490">

11. 👁 watched, 0.6 s after click at 225,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 225,712">

12. 👁 watched, 1.1 s after click at 225,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 225,712">

13. 👁 watched, 1.6 s after click at 225,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 225,712">

14. 👁 watched, 2.1 s after click at 225,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 225,712">

**The screen it ended on**, after: click at 225,712

<img src="final.png" width="512" alt="a running sleep shows on the watch face: the final screen">
