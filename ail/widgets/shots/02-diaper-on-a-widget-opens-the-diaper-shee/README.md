# Widgets · Diaper on a widget opens the Diaper sheet

✅ **Holds.** Tapping the 4×2 widget's Diaper button (spoken "Log diaper") opened the app on Home with the Diaper sheet over it. The sheet shows "Diaper" and "9:41 PM", is announced as "Diaper · 9:41 PM", and that is the time now (food at 6:40 PM, 3 h 01 m ago). It offers Pee, Poop and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper on a widget opens the Diaper sheet
Given a 4×2 widget on the home screen
When the parent taps its Diaper button, spoken "Log diaper"
Then the app opens on Home with the Diaper sheet, titled "Diaper ·" the time now, with Pee, Poop and Save
```

**Test data**

- a food feed logged 3h earlier, at 6:40 PM (from the Logs box: food 3h)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

**The screen it ended on**, after: click at 159,163

<img src="final.png" width="512" alt="Diaper on a widget opens the Diaper sheet: the final screen">
