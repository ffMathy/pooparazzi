# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 4:38 AM, the Feed sheet showed an unpicked "Expected 5:10 AM" chip under the nudges, which is 30 minutes after that feed to the nearest 5 minutes. The Diaper sheet now shows only the nudges (−15m, −10m, −5m, +5m), Pee, Poop and Save, with no Expected.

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

- typed “feed 3d 05:00; feed 3d 05:30; feed 2d 0…”
- feeds at 05:00 and 05:30 on each of the 3 days before today, plus 04:30 on 2 of them (3, 3 and 2 feeds), and Food logged 1 hour ago (4:38 AM)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
