# Watch · main after waking up

✅ **Holds.** After tapping Woke up (confirmed as "Woke up at 2:48 PM"), Main shows the sleep edge button reading "Start sleep" over the history icon and "just now" while the clock is still 2:48, and the screen reader gives its state as "Awake since 2:48 PM". No title line is shown under the system time or read by the screen reader.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- typed “sleep 10m to now”
- a sleep started 10 minutes earlier (2:37 PM), set up by resetting the phone with the log "sleep 10m to now" and synced to the watch
- that sleep ended at 2:48 PM with Woke up on the watch (slept 11m)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: type “sleep 10m to now” at 620,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 10m to now” at 620,489">

5. after: click at 956,498<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 956,498">

6. after: type “sleep 10m to now” at 620,497<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 10m to now” at 620,497">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 912,712">

9. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,490">

10. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,490">

11. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 227,490">

12. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="main after waking up: the final screen">
