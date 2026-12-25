# Widgets · Diaper on a widget opens the Diaper sheet

✅ **Holds.** Tapping the 4×2 widget's Diaper button (spoken "Log diaper") opened the app on Home with the Diaper sheet over it. The sheet is titled "Diaper · 1:04 AM" (the window title the screen reader reads, shown as "Diaper" with "1:04 AM" beneath), matching the phone's clock of 1:04 AM, and it shows Pee, Poop and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper on a widget opens the Diaper sheet
Given a 4×2 widget on the home screen
When the parent taps its Diaper button, spoken "Log diaper"
Then the app opens on Home with the Diaper sheet, titled "Diaper ·" the time now, with Pee, Poop and Save
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

**The screen it ended on**, after: click at 159,163

<img src="final.png" width="512" alt="Diaper on a widget opens the Diaper sheet: the final screen">
