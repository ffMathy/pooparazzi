# Watch · main after waking up

✅ **Holds.** After Woke up (logged as "Woke up at 8:39 AM", "Slept 11m"), Main shows the sleep edge button reading "Start sleep" over the history icon and "just now", with the clock still at 8:39. The screen reader gives its state as "Awake since 8:39 AM", the wake-up's time. The title line is empty: only the system time 8:39 is above the rows, and the screen reader lists no title.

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

- a sleep started at about 8:28 AM, roughly 10 minutes earlier, and ended with Woke up at 8:39 AM (shown as Slept 11m)
- no feeds or diapers logged on the watch

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,490">

4. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,490">

5. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,490">

6. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,490">

7. 👁 watched, 2.6 s after click at 227,490<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 227,490">

8. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,490">

9. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 227,490">

10. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="main after waking up: the final screen">
