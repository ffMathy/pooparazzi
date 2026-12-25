# Widgets · the widget's background opens Home

✅ **Holds.** Tapping the 4×2 widget's background, above its buttons, opened the app on Home: it shows "Last fed 1m", "Poop 1m · 1:05 AM", the Today summary and the Feed, Diaper and Start sleep buttons. No Feed or Diaper sheet is open, and the screen reader list has only Home's own items. "Start sleep" confirms the baby is awake.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the widget's background opens Home
Given a 4×2 widget on the home screen, with nothing just logged on it and the baby awake
When the parent taps the widget outside its buttons
Then the app opens on Home, with no sheet
```

**Test data**

- a 4×2 widget on the home screen, with the baby awake
- a food feed and a poop, both at 1:05 AM, already logged a minute before the tap

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the widget's background opens Home: the final screen">
