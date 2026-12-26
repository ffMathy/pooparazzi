# EditDiaper · a diaper with nothing ticked is a plain change

✅ **Holds.** After unticking Pee and tapping Save, the edit sheet closed and History for "Yesterday · Fri 25 Dec" lists one row reading "Diaper" at "9:00 AM", with the day's totals at 0 pee and 0 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper with nothing ticked is a plain change
Given the edit sheet of a pee diaper yesterday at 9:00 AM
When the parent unticks Pee and taps Save
Then yesterday lists "Diaper" at 9:00 AM
```

**Test data**

- a pee diaper logged yesterday (Fri 25 Dec) at 9:00 AM, on a newly installed app in the US region

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,27">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 160,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,298">

6. after: click at 87,313<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,313">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="a diaper with nothing ticked is a plain change: the final screen">
