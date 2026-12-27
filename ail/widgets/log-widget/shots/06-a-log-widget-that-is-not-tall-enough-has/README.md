# LogWidget · a log widget that is not tall enough has no status row

✅ **Holds.** After one tap on Start sleep, the Log and status widget at 240 × 130 shows the buttons "Feed", "Diaper" and "Woke up" (with "&lt;1m" under it). They fill the panel, with no receipt or Undo row above them. The sleep was logged: the separate Cover screen widget shows "Sleep started at 2:03 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log widget that is not tall enough has no status row
Given a 4×2 widget resized to 240 × 130
When the parent taps its Start sleep
Then the buttons read Feed, Diaper and Woke up, and there is no receipt row
```

**Test data**

- a fresh US install with one unnamed baby and no earlier logs
- the 4×2 Log and status widget resized to 240 × 130
- a sleep started at 2:03 AM from that widget

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: right-click at 160,84<br>
   <img src="step-06.png" width="512" alt="step 6: after: right-click at 160,84">

7. after: click at 159,425<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,425">

**The screen it ended on**, after: click at 220,116

<img src="final.png" width="512" alt="a log widget that is not tall enough has no status row: the final screen">
