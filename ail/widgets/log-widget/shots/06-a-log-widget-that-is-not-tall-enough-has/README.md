# LogWidget · a log widget that is not tall enough has no status row

✅ **Holds.** After one tap on Start sleep, the Log and status widget at 240 × 130 reads "Feed", "Diaper" and "Woke up" (with "&lt;1m" under it), and it has no receipt row: no "Sleep started" text and no Undo in that widget. The receipt shows only on the separate Cover screen widget.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log widget that is not tall enough has no status row
Given a 4×2 widget resized to 240 × 130
When the parent taps its Start sleep
Then the buttons read Feed, Diaper and Woke up, and there is no receipt row
```

**Test data**

- the Log and status (4×2) widget resized to 240 × 130
- a running sleep started at 1:45 PM from that widget's Start sleep

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 159,68<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 159,68">

3. after: click at 159,425<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,425">

4. 👁 watched, 0.6 s after click at 220,116<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 220,116">

5. 👁 watched, 1.1 s after click at 220,116<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 220,116">

6. 👁 watched, 1.6 s after click at 220,116<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 220,116">

7. 👁 watched, 2.1 s after click at 220,116<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 220,116">

8. 👁 watched, 2.6 s after click at 220,116<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 220,116">

9. 👁 watched, 3.1 s after click at 220,116<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 220,116">

**The screen it ended on**, after: click at 220,116

<img src="final.png" width="512" alt="a log widget that is not tall enough has no status row: the final screen">
