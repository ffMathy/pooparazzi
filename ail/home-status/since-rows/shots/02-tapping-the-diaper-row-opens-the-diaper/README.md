# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** After tapping the Poop row, the sheet titled "Edit diaper" is open. It shows a Time section reading 6:41 AM, which is the diaper's logged time, with the Today picker and the −5m, −1m, +1m and +5m steps. It shows the Pee box unchecked and the Poop box checked. It shows a Colour section (Yellow, Green, Brown, Black, Red, Pale) and a Texture section (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- typed “poop now”
- a poop diaper logged now (Mon 21 Dec 06:41) on a fresh US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop now” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “poop now” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop now” at 640,527">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

**The screen it ended on**, after: click at 160,356

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
