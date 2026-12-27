# QuickWidget · a narrow quick widget shows icons only

✅ **Holds.** The widget labelled "Feed, diaper and sleep widget · 180 × 100" shows three buttons with only their icons (bottle, diaper, moon) and no text labels; the screen reader list under that widget reads "Log feed · button", "Log diaper · button" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a narrow quick widget shows icons only
Given a 3×1 widget placed at 180 × 100
Then its three buttons show their icons only, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- a freshly installed app (New: US) with onboarding and the tour skipped, nothing logged, baby awake
- the 3×1 "Feed, diaper and sleep" widget resized from 260 × 100 to 180 × 100 on the home screen

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: right-click at 159,339<br>
   <img src="step-07.png" width="512" alt="step 7: after: right-click at 159,339">

**The screen it ended on**, after: click at 159,381

<img src="final.png" width="512" alt="a narrow quick widget shows icons only: the final screen">
