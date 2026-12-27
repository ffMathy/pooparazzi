# LogWidget · a log widget that is not tall enough has no status row

✅ **Holds.** The Log and status widget, labelled 240 × 130, shows only three buttons after one tap on Start sleep: "Feed", "Diaper" and "Woke up" (with "&lt;1m" under it). It has no receipt row: no "Sleep started" text or Undo in its panel, and the screen reader list goes straight from the widget's heading to Log feed, Log diaper and "Woke up, end sleep, Asleep &lt;1m". The receipt on screen belongs to the separate Cover screen widget.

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
- a running sleep started at 9:47 PM from that widget's Start sleep

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 159,67<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 159,67">

3. after: click at 159,425<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,425">

**The screen it ended on**, after: click at 220,115

<img src="final.png" width="512" alt="a log widget that is not tall enough has no status row: the final screen">
