# LogWidget · a small log widget keeps only the icons

✅ **Holds.** The Log and status (4×2) widget, resized to 120 × 100, shows three narrow buttons with only their icons (bottle, diaper, moon) and no labels or lines. The TalkBack list under "Log and status widget · 120 × 100" reads "Log feed", "Log diaper" and "Start sleep", each as a button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a small log widget keeps only the icons
Given a 4×2 widget resized to 120 × 100
Then its buttons show their icons only, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- a new US install with no logs
- the 4×2 Log and status widget resized to 120 × 100

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 160,84<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 160,84">

3. after: click at 159,469<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,469">

4. after: click at 956,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,497">

5. 👁 watched, 3.1 s after click at 359,711<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,711">

6. 👁 watched, 6.1 s after click at 359,711<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,711">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. after: click at 359,711<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,711">

9. after: right-click at 160,84<br>
   <img src="step-09.png" width="512" alt="step 9: after: right-click at 160,84">

**The screen it ended on**, after: click at 159,469

<img src="final.png" width="512" alt="a small log widget keeps only the icons: the final screen">
