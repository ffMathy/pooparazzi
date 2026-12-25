# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** After tapping the Poop row, the "Edit diaper" sheet is open. It shows Time (Today, 11:29 PM), Pee (unticked), Poop (ticked), Colour (Yellow, Green, Brown, Black, Red, Pale) and Texture (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- a poop diaper logged now (Today, Fri 25 Dec, 11:29 PM), with no colour or texture chosen

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 224,575<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 224,575">

4. after: click at 234,648<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 234,648">

**The screen it ended on**, after: click at 158,357

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
