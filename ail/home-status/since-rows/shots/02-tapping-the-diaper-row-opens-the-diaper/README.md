# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** Tapping the Poop row on Home opened a sheet titled "Edit diaper" showing Time (Today, 8:53 PM), the Pee and Poop tiles with Poop checked, Colour (Yellow, Green, Brown, Black, Red, Pale) and Texture (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- a poop diaper logged now, at 8:53 PM on Thu 24 Dec, with no colour or texture chosen

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 232,566<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 232,566">

4. after: click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,647">

5. after: click at 158,357<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 158,357">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
