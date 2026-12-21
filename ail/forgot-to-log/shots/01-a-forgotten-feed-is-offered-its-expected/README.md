# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 5:29 AM (Lamp: "Last fed 1h 01m"), the Feed sheet offered "Expected 6:00 AM" under the nudges, not picked: 30 minutes after that feed, to the nearest 5 minutes. The Diaper sheet now open shows its nudges (−15m, −10m, −5m, +5m) and then Pee and Poop, with no Expected chip, and the screen-reader list confirms none.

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

- typed “feed 3d 06:00; feed 3d 06:30; feed 2d 0…”
- feeds 30 minutes apart at 06:00 and 06:30 three days ago, 05:30, 06:00 and 06:30 on each of the two days before today, and Food today at about 5:29 AM, an hour before now (logged via New: US)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3d 06:00; feed 3d 06:30; feed 2d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3d 06:00; feed 3d 06:30; feed 2d 0…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 265,282<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 265,282">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 265,283<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 265,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
