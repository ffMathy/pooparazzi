# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week's feeds logged and Food logged 30 minutes ago (the Lamp reads "Last fed 30 m, 12:11 AM · Food"), tapping Feed opens the Feed sheet at 12:41 AM. It shows the −15m/−10m/−5m/+5m nudges and then goes straight to Breast, Bottle, Food and Just the time. There is no "Expected" chip, and the screen reader list has no Expected entry either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “feed 1d 00:00; feed 1d 00:30; feed 1d 0…”
- feeds Sat 19 Dec 00:00, 00:30, 01:00; Fri 18 Dec 00:00, 00:30, 01:00; Thu 17 Dec 00:15, 00:45 on a fresh US install
- Food logged 30 minutes ago (Sun 20 Dec 00:11)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
