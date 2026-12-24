# Watch · main after waking up

✅ **Holds.** Back on Main at 6:53, the sleep edge button reads "Start sleep" over "just now" after the history icon, and is spoken "Start sleep · Awake since 6:53 AM", matching the "Woke up at 6:53 AM" confirmation. The title line is empty: only the system time 6:53 is at the top, and the screen reader lists nothing but the Feed, Diaper and Start sleep buttons.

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

- a sleep started at 6:42 AM and ended with Woke up at 6:53 AM (slept 11m), with no feeds or diapers logged

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 227,480">

3. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 227,480">

4. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 227,480">

5. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 227,480">

6. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 5.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="main after waking up: the final screen">
