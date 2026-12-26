# Widgets · Diaper on a widget opens the Diaper sheet

✅ **Holds.** Tapping the 4×2 widget's Diaper button (spoken "Log diaper") opened the app on Home, dimmed behind the Diaper sheet. The sheet is titled "Diaper" with 8:06 AM below it, read by TalkBack as "Diaper · 8:06 AM", which was the phone's time at the tap. It shows Pee, Poop and Save.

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
