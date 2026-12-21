# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** Last fed was 1:40 PM. The Feed sheet offered "Expected 2:10 PM" under the nudges: 1:40 + 30 min, outlined with its icon, so not picked (seen at step 4). The Diaper sheet now shows only the nudges (−15m, −10m, −5m, +5m disabled) and then Pee/Poop, with no Expected chip; the screen reader list also goes from "5 minutes later" straight to "Pee".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a forgotten feed is offered its expected time
Given feeds 30 minutes apart at about this time of day, three on each of the two days before today and two on the day before those, and Food logged an hour ago
When the parent taps Feed
Then under the nudges the sheet offers "Expected" with the time 30 minutes after that feed, to the nearest 5 minutes, not picked
And the Diaper sheet offers no Expected
```

**Test data**

- typed “food 3d 13:30; food 3d 14:00; food 2d 1…”
- food logged 3 days ago at 13:30 and 14:00, 2 days and 1 day ago at 13:30, 14:00 and 14:30, and today at 1h ago (1:40 PM), on a US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 264,283<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 264,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
