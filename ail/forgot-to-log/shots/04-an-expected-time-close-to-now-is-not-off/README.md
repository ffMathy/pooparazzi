# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "Last fed 30m, 9:26 AM · Food", now 9:56 AM), the Feed sheet shows the time 9:56 AM, the nudges −15m, −10m, −5m and +5m, and directly under them Breast, Bottle, Food and Just the time. No "Expected" chip is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1d 08:30; food 1d 09:00; food 1d 0…”
- Food feeds at 08:30, 09:00 and 09:30 on each of the two days before today (Fri 25 and Thu 24 Dec)
- Food feeds at 08:30 and 09:00 three days ago (Wed 23 Dec)
- Food logged 30 minutes ago, at 9:26 AM today (Sat 26 Dec, now 9:56 AM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
