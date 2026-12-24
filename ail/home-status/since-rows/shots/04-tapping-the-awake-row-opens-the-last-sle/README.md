# SinceRows · tapping the Awake row opens the last sleep

✅ **Holds.** Tapping the Awake row (Awake, 1m · 10:44 AM) opened "Edit sleep" with Fell asleep Today 10:24 AM, the sleep's logged start, and Woke up Today 10:44 AM, its end; Duration reads 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- a sleep started 20 minutes ago at 10:24 AM on Thu 24 Dec, ended at 10:44 AM with Woke up and Done

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,641">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 234,648<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,648">

7. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,311">

8. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 159,311

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
