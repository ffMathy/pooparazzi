# YourBaby · a birth date can't be in the future

✅ **Holds.** The picker opened from "Add birth date" was titled "Birth date" and showed December 2026, the current month. Tomorrow (Dec 21) was read as disabled, so it couldn't be tapped. After tapping Cancel the dialog closed and the pill on Your baby still reads "Add birth date" with the plus icon.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a birth date can't be in the future
Given the birth date picker open on Your baby
Then it is titled "Birth date", shows the current month, and tomorrow can't be tapped
When the parent taps Cancel
Then the pill still reads "Add birth date"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 83,203<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 83,203">

4. after: scroll down at 640,300<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 640,300">

**The screen it ended on**, after: click at 216,438

<img src="final.png" width="512" alt="a birth date can't be in the future: the final screen">
