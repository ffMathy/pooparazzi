# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** Tapping the Poop row on Home opened "Edit diaper" (Today · Sat 26 Dec), showing Time 4:37 AM, Pee (unticked), Poop (ticked), Colour (Yellow, Green, Brown, Black, Red, Pale) and Texture (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- a poop diaper logged now through the Diaper sheet, at 4:37 AM on Sat 26 Dec
- an earlier pee diaper at 4:36 AM, already logged by the harness ("pee now")

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 231,566<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,566">

4. after: click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,647">

**The screen it ended on**, after: click at 150,357

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
