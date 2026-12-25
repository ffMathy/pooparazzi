# EditFeed · changing a feed's type to breast

✅ **Holds.** After tapping Breast, ticking Left and tapping Save, the sheet closed and yesterday (Thu 24 Dec) lists one feed row reading "Breast · Left" with 11:00 AM; the Bottle row is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing a feed's type to breast
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Breast, ticks Left and taps Save
Then yesterday lists "Breast · Left" at 11:00 AM
```

**Test data**

- a Bottle feed logged yesterday (Thu 24 Dec) at 11:00 AM, with the phone's time at Fri 25 Dec 20:20

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 65,156<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 65,156">

3. after: click at 87,428<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 87,428">

**The screen it ended on**, after: click at 233,615

<img src="final.png" width="512" alt="changing a feed's type to breast: the final screen">
