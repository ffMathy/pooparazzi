# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "30m", "1:53 AM · Food"), tapping Feed opened the Feed sheet at 2:23 AM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1d 01:00; food 1d 01:30; food 1d 0…”
- Food at 1:00, 1:30 and 2:00 AM on Wed 23 Dec and on Tue 22 Dec
- Food at 1:00 and 1:30 AM on Mon 21 Dec
- Food 30 minutes ago, at 1:53 AM on Thu 24 Dec (time now 2:23 AM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 01:00; food 1d 01:30; food 1d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 01:00; food 1d 01:30; food 1d 0…” at 620,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1d 01:00; food 1d 01:30; food 1d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 01:00; food 1d 01:30; food 1d 0…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
