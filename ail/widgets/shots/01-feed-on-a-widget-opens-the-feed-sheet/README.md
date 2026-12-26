# Widgets · Feed on a widget opens the Feed sheet

✅ **Holds.** Tapping Feed on the 4×2 widget opened the app on Home ("Last fed –", "No feeds yet" behind the sheet) with the Feed sheet, titled "Feed" with "3:14 AM" (spoken as "Feed · 3:14 AM"), the phone's time now, and offering Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on a widget opens the Feed sheet
Given a 4×2 widget on the home screen
When the parent taps its Feed button, spoken "Log feed"
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now, with Breast, Bottle, Food and Just the time
```

**Test data**

- a freshly installed app (US) with onboarding skipped and no feeds logged, with the 4×2 widget on the home screen

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

**The screen it ended on**, after: click at 66,163

<img src="final.png" width="512" alt="Feed on a widget opens the Feed sheet: the final screen">
