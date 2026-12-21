# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** The Feed sheet (7:11 PM) shows only the nudges −15m, −10m, −5m and +5m, then Breast, Bottle, Food and Just the time. The screen-reader list goes from the nudges straight to "Breast", so there is no "Expected" chip. The week's 30-minute rhythm after Food at 6:41 PM points to 7:11 PM, which is now, so nothing is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 73h30m; food 73h; food 49h30m; foo…”
- feeds logged Fri 18 Dec 17:41 and 18:11; Sat 19 and Sun 20 Dec at 17:41, 18:11 and 18:41
- Food logged 30 minutes ago (Mon 21 Dec 18:41, shown as 6:41 PM on the Lamp)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,526">

3. after: click at 363,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,711">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,526">

6. after: click at 363,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,711">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
