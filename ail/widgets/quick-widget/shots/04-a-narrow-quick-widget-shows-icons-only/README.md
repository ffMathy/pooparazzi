# QuickWidget · a narrow quick widget shows icons only

✅ **Holds.** The 3×1 widget, captioned "Feed, diaper and sleep widget · 180 × 100", shows three buttons with only their icons (bottle, diaper, moon) and no labels. The screen reader list reads its buttons, just before the Pooparazzi, Mail and Settings icons, as "Log feed", "Log diaper" and "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a narrow quick widget shows icons only
Given a 3×1 widget placed at 180 × 100
Then its three buttons show their icons only, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- typed “feed 3h”
- a new US install with one feed logged 3 hours ago, the baby awake
- the 3×1 widget resized to 180 × 100 from its long-press sizes

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,453">

3. after: type “feed 3h” at 630,451<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “feed 3h” at 630,451">

4. 👁 watched, 4.2 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 356,712">

5. 👁 watched, click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,712">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: right-click at 159,267<br>
   <img src="step-07.png" width="512" alt="step 7: after: right-click at 159,267">

8. after: click at 159,381<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,381">

**The screen it ended on**, after: scroll down at 640,120

<img src="final.png" width="512" alt="a narrow quick widget shows icons only: the final screen">
