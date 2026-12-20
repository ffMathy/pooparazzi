# EditFeed · a bottle feed's sheet

✅ **Holds.** Tapping yesterday's bottle row opened "Edit feed" (Yesterday · Sat 19 Dec). It shows "Type · Optional" with Bottle picked (check mark, filled), "Contents · Optional" with Milk and Formula, and "Amount · Optional" reading "No amount". There is a single Time block with the day reading "Yesterday" and the time 11:00 AM.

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
- a Bottle feed logged yesterday (Sat 19 Dec) at 11:00 AM on a new US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “bottle 1d 11:00” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “bottle 1d 11:00” at 640,526">

3. after: click at 363,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,711">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 35,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 35,78">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a bottle feed's sheet: the final screen">
