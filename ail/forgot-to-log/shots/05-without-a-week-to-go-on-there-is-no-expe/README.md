# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install (New: US) with only Food logged an hour ago (the Lamp reads "Last fed 1h 00m, 4:41 AM · Food"), tapping Feed opens the Feed sheet at 5:41 AM. Under the nudges −15m/−10m/−5m/+5m come straight Breast, Bottle, Food and Just the time. There is no "Expected" chip, and the screen reader list has none either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: without a week to go on there is no Expected
Given Food logged an hour ago on a fresh install
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1h”
- a fresh US install with one log: Food an hour before now (4:41 AM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: type “food 1h” at 640,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “food 1h” at 640,527">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
