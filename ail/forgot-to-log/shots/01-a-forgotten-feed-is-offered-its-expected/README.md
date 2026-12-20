# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 11:38 PM (1h 01m ago), the Feed sheet offered "Expected 12:10 AM" under the nudges, not picked. That is 11:38 PM + 30 minutes, to the nearest 5. The Diaper sheet now shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “feed 1d 00:00; feed 1d 00:30; feed 1d 0…”
- feeds 30 minutes apart at 00:00, 00:30 and 01:00 one and two days ago, and at 00:15 and 00:45 three days ago
- Food logged an hour before now (11:38 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 1d 00:00; feed 1d 00:30; feed 1d 0…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 264,283<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 264,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
