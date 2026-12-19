# EditDiaper · a diaper with nothing ticked is a plain change

✅ **Holds.** After unticking Pee and tapping Save, the Edit diaper sheet closed and yesterday's list (Fri 18 Dec) shows a "Diaper" row at 9:00 AM. The totals read 0 pee and 0 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper with nothing ticked is a plain change
Given the edit sheet of a pee diaper yesterday at 9:00 AM
When the parent unticks Pee and taps Save
Then yesterday lists "Diaper" at 9:00 AM
```

**Test data**

- a diaper yesterday (Fri 18 Dec) at 9:00 AM, first saved as a pee diaper (Poop unticked), then saved with nothing ticked

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,345<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,345">

3. after: click at 231,316<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,316">

4. after: click at 233,614<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,614">

5. after: click at 159,345<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,345">

6. after: click at 87,316<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,316">

**The screen it ended on**, after: click at 233,614

<img src="final.png" width="512" alt="a diaper with nothing ticked is a plain change: the final screen">
