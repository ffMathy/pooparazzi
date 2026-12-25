# QuickWidget · Feed on the quick widget opens the Feed sheet

✅ **Holds.** Tapping Feed on the 260 × 100 widget opened the app on Home ("Baby", "Last fed", "No feeds yet" behind) with the Feed sheet up. Its title shows "Feed" over "12:15 PM", and the screen reader names it "Feed · 12:15 PM". The phone read 12:14 PM just before the tap, so that is the time now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on the quick widget opens the Feed sheet
Given a 3×1 widget at 260 × 100
When the parent taps its Feed
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now
```

**Test data**

- a 3×1 quick widget set to 260 × 100 on the home screen, for a baby with no feeds logged

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 159,268<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 159,268">

3. after: click at 159,292<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,292">

**The screen it ended on**, after: click at 93,303

<img src="final.png" width="512" alt="Feed on the quick widget opens the Feed sheet: the final screen">
