# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 10:19 PM (1h 01m ago), the Feed sheet offered "Expected 10:50 PM" under the nudges, unchecked (not picked). 10:19 + 30 min is 10:49, which rounds to 10:50. The Diaper sheet now shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “feed 3d 22:30; feed 3d 23:00; feed 2d 2…”
- feeds at 22:30, 23:00 and 23:30 on each of the two days before today, and at 22:30 and 23:00 three days ago, on a fresh US install
- Food logged 1 hour ago (10:19 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 264,283<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 264,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
