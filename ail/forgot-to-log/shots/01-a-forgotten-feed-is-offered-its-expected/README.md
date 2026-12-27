# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 4:33 PM and the time now 5:33 PM, tapping Feed showed "Expected 5:05 PM" under the nudges, outlined and not picked (4:33 + 30 min = 5:03, which rounds to 5:05). The Diaper sheet now on screen goes from the nudges (−15m, −10m, −5m, +5m) straight to Pee, Poop and Save, with no Expected.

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

- typed “food 1d 16:00; food 1d 16:30; food 1d 1…”
- Food at 16:00, 16:30 and 17:00 on each of the two days before today
- Food at 16:00 and 16:30 three days ago
- Food an hour ago, at 4:33 PM today (now 5:33 PM)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 16:00; food 1d 16:30; food 1d 1…” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 16:00; food 1d 16:30; food 1d 1…” at 630,444">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 265,283<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 265,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
