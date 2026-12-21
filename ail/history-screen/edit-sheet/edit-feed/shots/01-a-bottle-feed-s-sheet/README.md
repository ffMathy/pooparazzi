# EditFeed · a bottle feed's sheet

✅ **Holds.** After tapping yesterday's Bottle row, the "Edit feed" sheet opened. It shows "Type · Optional" with Bottle picked (checked and filled), "Contents · Optional" with Milk and Formula, and "Amount · Optional" (No amount, a slider). It has one Time block, with the "Yesterday" chip and 11:00 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a bottle feed's sheet
Given a Bottle feed yesterday at 11:00 AM
When the parent taps its row on yesterday
Then "Edit feed" opens with "Type · Optional" and Bottle picked, "Contents · Optional" with Milk and Formula, and "Amount · Optional"
And one Time block reads "Yesterday" and 11:00 AM
```

**Test data**

- typed “bottle 1d 11:00”
- a fresh US install with one Bottle feed logged yesterday (Sun 20 Dec) at 11:00

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “bottle 1d 11:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “bottle 1d 11:00” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,27">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a bottle feed's sheet: the final screen">
