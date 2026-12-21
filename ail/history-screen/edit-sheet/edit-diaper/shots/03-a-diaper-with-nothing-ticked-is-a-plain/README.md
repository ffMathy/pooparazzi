# EditDiaper · a diaper with nothing ticked is a plain change

✅ **Holds.** After unticking Pee and tapping Save, the sheet closed and History for Yesterday · Sun 20 Dec lists one row, "Diaper" at "9:00 AM", with 0 pee and 0 poop in the summary.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper with nothing ticked is a plain change
Given the edit sheet of a pee diaper yesterday at 9:00 AM
When the parent unticks Pee and taps Save
Then yesterday lists "Diaper" at 9:00 AM
```

**Test data**

- a pee diaper yesterday (Sun 20 Dec) at 9:00 AM, logged as 'pee 1d 09:00'

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,27">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

6. after: click at 159,298<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,298">

7. after: click at 87,312<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,312">

**The screen it ended on**, after: click at 233,614

<img src="final.png" width="512" alt="a diaper with nothing ticked is a plain change: the final screen">
