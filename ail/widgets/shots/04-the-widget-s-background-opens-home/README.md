# Widgets · the widget's background opens Home

✅ **Holds.** Tapping the 4×2 widget's background, outside its buttons, opened the app on Home: it shows "Baby", "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. No Feed or Diaper sheet is open, and the screen reader list has only Home's items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the widget's background opens Home
Given a 4×2 widget on the home screen, with nothing just logged on it and the baby awake
When the parent taps the widget outside its buttons
Then the app opens on Home, with no sheet
```

**Test data**

- a fresh US install with the default baby "Baby", no feeds or diapers logged, and the baby awake
- the 4×2 widget on the home screen, showing nothing just logged and Start sleep

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the widget's background opens Home: the final screen">
