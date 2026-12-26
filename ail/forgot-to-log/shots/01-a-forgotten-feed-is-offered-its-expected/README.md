# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food last logged at 3:28 AM (an hour before 4:28 AM) and the earlier days' feeds 30 minutes apart, tapping Feed showed "Expected 4:00 AM" under the nudges, outlined and not picked: 3:28 + 30 min = 3:58, to the nearest 5 minutes 4:00. The Diaper sheet, on screen now, shows only the nudges (−15m, −10m, −5m, +5m), Pee, Poop and Save, with no Expected.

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

- typed “food 3d 03:00; food 3d 03:30; food 2d 0…”
- feeds (Food) three days ago at 03:00 and 03:30
- feeds (Food) two days ago at 03:00, 03:30 and 04:00
- feeds (Food) yesterday at 03:00, 03:30 and 04:00
- Food logged 60 minutes ago, at 3:28 AM, with the phone's time at 4:28 AM

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 03:00; food 3d 03:30; food 2d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 03:00; food 3d 03:30; food 2d 0…” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,552">

8. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,552">

9. 👁 watched, click at 265,283<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 265,283">

10. 👁 watched, 0.9 s after click at 265,283<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 265,283">

11. 👁 watched, click at 234,552<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 234,552">

12. 👁 watched, 0.9 s after click at 234,552<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 234,552">

13. 👁 watched, 1.7 s after click at 234,552<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 234,552">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
