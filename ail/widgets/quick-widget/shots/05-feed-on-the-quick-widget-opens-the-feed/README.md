# QuickWidget · Feed on the quick widget opens the Feed sheet

✅ **Holds.** Tapping Feed on the 260 × 100 widget opened the app on Home ("Last fed 3h 01m", 7:01 PM, dimmed behind) with the Feed sheet open. The screen reader list gives the sheet's title as "Feed · 10:02 PM", drawn as "Feed" with "10:02 PM" beneath it. 10:02 PM is the time now: 3 h 01 m after the 7:01 PM feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on the quick widget opens the Feed sheet
Given a 3×1 widget at 260 × 100
When the parent taps its Feed
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now
```

**Test data**

- a feed logged 3 h before the install (Sun 27 Dec 19:01)
- a 3×1 widget resized from 180 × 100 to 260 × 100 on the home screen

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
