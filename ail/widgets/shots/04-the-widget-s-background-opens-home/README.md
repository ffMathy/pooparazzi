# Widgets · the widget's background opens Home

✅ **Holds.** Tapping the 4×2 widget's background, outside its buttons, opened the app on Home ("Last fed 1m", Poop, Today, and the Feed, Diaper and Start sleep buttons), with no Feed or Diaper sheet over it; the screen reader list also shows only Home's items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the widget's background opens Home
Given a 4×2 widget on the home screen, with nothing just logged on it and the baby awake
When the parent taps the widget outside its buttons
Then the app opens on Home, with no sheet
```

**Test data**

- a 4×2 "Log and status" widget on the home screen
- a Food feed at 6:15 AM and a poop at 6:15 AM, 1 minute before the tap, with the baby awake

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the widget's background opens Home: the final screen">
