# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food last logged at 8:53 AM (about an hour ago), tapping Feed showed an outlined, unpicked "Expected 9:25 AM" chip under the nudges: 8:53 + 30 min = 9:23, to the nearest 5 minutes 9:25. The Diaper sheet, open now at 9:54 AM, shows only the nudges, Pee, Poop and Save, with no Expected chip.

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

- typed “food 1d 08:30; food 1d 09:00; food 1d 0…”
- food at 8:30, 9:00 and 9:30 on each of the two days before today (Fri 25 and Thu 24 Dec)
- food at 8:30 and 9:00 three days ago (Wed 23 Dec)
- food logged 1 hour ago today (8:53 AM)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 08:30; food 1d 09:00; food 1d 0…” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 85,553">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 265,284<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 265,284">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
