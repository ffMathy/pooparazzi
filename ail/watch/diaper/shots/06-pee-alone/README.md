# WatchDiaper · pee alone

✅ **Holds.** With only Pee ticked, tapping Save showed Logged reading "Pee at 10:01 AM" (spoken "Pee at 10:01 AM"), which is the time of the Diaper tap shown in the Diaper title, although the clock was already at 10:02. Main then showed "Pee 1m ago".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pee alone
Given Diaper, opened just now
When the parent ticks Pee and taps Save
Then Logged reads "Pee at" the time of the Diaper tap
```

**Test data**

- a pee-only diaper logged on the watch at 10:01 AM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,376<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,376">

3. after: click at 133,254<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 133,254">

4. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,496">

5. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,496">

6. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,496">

7. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,496">

8. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,496">

9. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="pee alone: the final screen">
