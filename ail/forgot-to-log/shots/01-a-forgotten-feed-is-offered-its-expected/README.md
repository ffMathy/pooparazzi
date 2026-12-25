# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food last logged at 12:42 PM (1h 00m ago, now 1:42 PM), the Feed sheet offered "Expected 1:10 PM" under the nudges, outlined with the upcoming icon and not picked: 12:42 + 30 min = 1:12, to the nearest 5 minutes 1:10. The Diaper sheet now open shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “food 3d 13:00; food 3d 13:30; food 2d 1…”
- Food logged at 13:00 and 13:30 three days ago (Tue 22 Dec)
- Food logged at 13:00, 13:30 and 14:00 two days ago (Wed 23 Dec)
- Food logged at 13:00, 13:30 and 14:00 yesterday (Thu 24 Dec)
- Food logged an hour ago, at 12:42 PM today (Fri 25 Dec, now 1:42 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 13:00; food 3d 13:30; food 2d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 13:00; food 3d 13:30; food 2d 1…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 85,552<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,552">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

**The screen it ended on**, after: click at 233,552

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
