# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 6:27 PM (an hour ago), the Feed sheet offered "Expected 6:55 PM" under the nudges, outlined and not picked: 30 minutes after that feed, to the nearest 5 minutes. The Diaper sheet, on screen now at 7:27 PM, shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “food 1d 18:00; food 1d 18:30; food 1d 1…”
- feeds (Food) at 18:00, 18:30 and 19:00 on each of the two days before today
- feeds (Food) at 18:00 and 18:30 three days ago
- Food logged an hour ago, at 6:27 PM (now 7:27 PM)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 18:00; food 1d 18:30; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 18:00; food 1d 18:30; food 1d 1…” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 85,553">

5. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 85,553">

6. 👁 watched, click at 265,283<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 265,283">

7. 👁 watched, 0.9 s after click at 265,283<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 265,283">

8. 👁 watched, click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 233,553">

9. 👁 watched, 0.9 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 233,553">

10. 👁 watched, 1.7 s after click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
