# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up, the sleep edge button reads "Start sleep" over the history icon and "just now", and the screen reader says "Start sleep · Awake since 6:44 PM", matching the confirmation "Woke up at 6:44 PM, Slept 10m". The title line is empty: only the system time 6:44 is above the rows, and the screen reader reads no title.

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

- a new install with a running sleep logged as "sleep 10m to now" (started 6:34 PM), no feeds or diapers
- that sleep ended on the watch with Woke up at 6:44 PM (slept 10 minutes)

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: click at 227,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,490">

5. after: let 10 min pass<br>
   <img src="step-05.png" width="512" alt="step 5: after: let 10 min pass">

6. after: click at 494,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 494,712">

7. after: click at 357,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 357,712">

8. after: click at 951,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 951,712">

9. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,490">

10. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,490">

11. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,490">

12. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,490">

13. 👁 watched, 2.6 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 227,490">

14. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,490">

15. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.6 s after click at 227,490">

16. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="main after waking up: the final screen">
