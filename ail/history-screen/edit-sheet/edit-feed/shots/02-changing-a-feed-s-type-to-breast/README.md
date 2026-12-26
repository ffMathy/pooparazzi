# EditFeed · changing a feed's type to breast

✅ **Holds.** After tapping Breast, ticking Left and tapping Save, the sheet closed and History for "Yesterday · Fri 25 Dec" lists one row, "Breast · Left" at 11:00 AM, with the day's count still at 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing a feed's type to breast
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Breast, ticks Left and taps Save
Then yesterday lists "Breast · Left" at 11:00 AM
```

**Test data**

- a Bottle feed yesterday (Fri 25 Dec) at 11:00 AM, logged with "bottle 1d 11:00", then changed to Breast · Left

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 65,156<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 65,156">

3. after: click at 87,428<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 87,428">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="changing a feed's type to breast: the final screen">
