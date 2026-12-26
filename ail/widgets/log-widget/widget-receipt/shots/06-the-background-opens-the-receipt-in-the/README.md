# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** Tapping the widget's background opened the app on Home ("Awake · &lt;1m · 8:19 AM") with the receipt sheet "Woke up", "8:19 AM · Slept 15m", its window spoken as "Woke up · 8:19 AM", which is the time now. It shows Undo, the nudges −15m, −10m, −5m and +5m (dimmed), Edit and Done. The sleep ran from 8:04 to 8:19 AM, so "Slept 15m" is its length.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a sleep started 15 minutes ago (8:04 AM), logged with New: US and "sleep 15m to now"
- that sleep ended at 8:19 AM with Woke up on the 4×2 widget

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.7 s after click at 359,712">

3. 👁 watched, click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
