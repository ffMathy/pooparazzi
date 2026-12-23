# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food last logged at 12:15 PM (1h 00m ago, now 1:15 PM), tapping Feed showed "Expected 12:45 PM" under the nudges, outlined and not picked: 30 minutes after that feed. The Diaper sheet now on screen shows only the nudges (−15m, −10m, −5m, +5m), Pee, Poop and Save, with no Expected.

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

- typed “food 3d 12:30; food 3d 13:00; food 2d 1…”
- Food logged 3 days ago at 12:30 and 13:00
- Food logged 2 days ago at 12:30, 13:00 and 13:30
- Food logged 1 day ago at 12:30, 13:00 and 13:30
- Food logged today an hour ago (12:15 PM, with the phone's time at 1:15 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 12:30; food 3d 13:00; food 2d 1…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 12:30; food 3d 13:00; food 2d 1…” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
