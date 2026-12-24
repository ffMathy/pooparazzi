# Widgets · Feed on a widget opens the Feed sheet

✅ **Holds.** Tapping the 4×2 widget's Feed button (spoken "Log feed") opened the app on Home, dimmed behind, with the Feed sheet on top. Its title shows as "Feed" with "7:55 PM" beneath, and is read as "Feed · 7:55 PM", the phone's time at the tap. The sheet offers Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on a widget opens the Feed sheet
Given a 4×2 widget on the home screen
When the parent taps its Feed button, spoken "Log feed"
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now, with Breast, Bottle, Food and Just the time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

**The screen it ended on**, after: click at 66,163

<img src="final.png" width="512" alt="Feed on a widget opens the Feed sheet: the final screen">
