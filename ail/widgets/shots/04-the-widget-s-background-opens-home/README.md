# Widgets · the widget's background opens Home

✅ **Holds.** Tapping the 4×2 widget's background above its buttons (with Feed 3h 00m and Start sleep showing) opened the app on Home: "Baby", "Last fed 3 h 00 m", Today's counts, and the Feed, Diaper and Start sleep buttons, with no Feed or Diaper sheet over it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the widget's background opens Home
Given a 4×2 widget on the home screen, with nothing just logged on it and the baby awake
When the parent taps the widget outside its buttons
Then the app opens on Home, with no sheet
```

**Test data**

- a fresh US install with one food feed logged 3 hours ago (6:43 PM), no sleep running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the widget's background opens Home: the final screen">
