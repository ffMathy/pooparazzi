# YourBaby · a birth date can't be in the future

✅ **Holds.** The picker opened from Your baby was titled "Birth date" and showed December 2026, the current month, with today (25) circled and 26 onwards greyed. Tapping tomorrow (26) selected nothing: the headline stayed "Selected date" and the current selection stayed None. After Cancel, the pill on Your baby still reads "Add birth date".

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

- a new US install on Your baby, with no name typed and no birth date picked

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 83,204<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 83,204">

**The screen it ended on**, after: click at 216,438

<img src="final.png" width="512" alt="a birth date can't be in the future: the final screen">
