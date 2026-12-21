# EditFeed · changing a feed's type to breast

✅ **Holds.** After tapping Breast, ticking Left and tapping Save, the sheet closed. Yesterday (Sun 20 Dec) now lists one row, "Breast · Left" at 11:00 AM, and the screen reader reads "Breast, Left, 11:00 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing a feed's type to breast
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Breast, ticks Left and taps Save
Then yesterday lists "Breast · Left" at 11:00 AM
```

**Test data**

- a Bottle feed logged yesterday (Sun 20 Dec) at 11:00 AM through the test bar's "bottle 1d 11:00"

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 65,156<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 65,156">

3. after: click at 86,427<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 86,427">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="changing a feed's type to breast: the final screen">
