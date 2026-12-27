# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** Tapping the "Poop, just now · 10:14 PM" row opened "Edit diaper". It shows Time (Today, 10:14 PM), Pee (unticked), Poop (ticked), Colour (Yellow, Green, Brown, Black, Red, Pale) and Texture (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- a poop diaper logged now (Sat 26 Dec, 10:14 PM) through Home's Diaper button, with no colour or texture

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 1.1 s after click at 160,356<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,356">

6. 👁 watched, 2.1 s after click at 160,356<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,356">

7. 👁 watched, 3.1 s after click at 160,356<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 160,356">

**The screen it ended on**, after: click at 160,356

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
