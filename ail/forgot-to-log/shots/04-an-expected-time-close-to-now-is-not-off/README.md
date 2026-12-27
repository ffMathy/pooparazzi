# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With Food logged 30 minutes ago (5:05 PM, now 5:35 PM) and the week's feeds 30 minutes apart, the Feed sheet shows only the nudges −15m, −10m, −5m and +5m, followed directly by Breast, Bottle, Food and Just the time. No "Expected" chip is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1d 16:00; food 1d 16:30; food 1d 1…”
- Food logged at 16:00, 16:30 and 17:00 on each of the two days before today (Sat 26 and Fri 25 Dec)
- Food logged at 16:00 and 16:30 three days ago (Thu 24 Dec)
- Food logged 30 minutes ago today (Sun 27 Dec, 5:05 PM, with the phone's time at 5:35 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 16:00; food 1d 16:30; food 1d 1…” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 16:00; food 1d 16:30; food 1d 1…” at 630,451">

3. after: click at 956,452<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,452">

4. after: type “food 1d 16:00; food 1d 16:30; food 1d 1…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 16:00; food 1d 16:30; food 1d 1…”">

5. after: click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 356,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
