# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "Last fed 30m, 4:42 PM · Food"), tapping Feed at 5:12 PM opened the Feed sheet with the nudges −15m, −10m, −5m, +5m directly followed by Breast, Bottle, Food and Just the time. No "Expected" chip appears under the nudges, and none appeared over the 3 seconds watched.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 16:00; food 3d 16:30; food 2d 1…”
- Food 3 days ago at 16:00 and 16:30
- Food 2 days ago at 16:00, 16:30 and 17:00
- Food 1 day ago at 16:00, 16:30 and 17:00
- Food today 30 minutes ago (4:42 PM, with the phone's time at 5:12 PM)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 16:00; food 3d 16:30; food 2d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 16:00; food 3d 16:30; food 2d 1…” at 630,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “food 3d 16:00; food 3d 16:30; food 2d 1…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 16:00; food 3d 16:30; food 2d 1…”">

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

10. 👁 watched, 3.1 s after click at 85,552<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 85,552">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
