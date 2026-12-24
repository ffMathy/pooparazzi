# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week's feeds 30 minutes apart logged and Food logged 30 minutes ago (Lamp: "30m", "10:05 AM · Food"), tapping Feed at 10:35 AM opened the Feed sheet. Under the nudges −15m, −10m, −5m, +5m come Breast, Bottle, Food and Just the time directly: no "Expected" chip is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1d 09:00; food 1d 09:30; food 1d 1…”
- food at 9:00, 9:30 and 10:00 on each of the two days before today
- food at 9:00 and 9:30 three days ago
- food 30 minutes ago (10:05 AM today, with the time now 10:35 AM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 09:00; food 1d 09:30; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 09:00; food 1d 09:30; food 1d 1…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 1d 09:00; food 1d 09:30; food 1d 1…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 09:00; food 1d 09:30; food 1d 1…” at 630,496">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,552">

8. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,552">

9. 👁 watched, 2.1 s after click at 85,552<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 85,552">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
