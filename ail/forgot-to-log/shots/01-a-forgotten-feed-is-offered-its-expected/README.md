# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 6:38 PM and the time now 7:38 PM, tapping Feed opened a sheet offering "Expected 7:10 PM" under the nudges, outlined and not picked (6:38 + 30 min = 7:08, to the nearest 5 minutes 7:10). The Diaper sheet, open now, shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “food 3d 18:30; food 3d 19:00; food 2d 1…”
- Food logged 3 days ago at 18:30 and 19:00
- Food logged 2 days ago at 18:15, 18:45 and 19:15
- Food logged 1 day ago at 18:15, 18:45 and 19:15
- Food logged 60 minutes ago (6:38 PM, with the time now 7:38 PM)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,553">

9. 👁 watched, click at 265,283<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 265,283">

10. 👁 watched, 0.9 s after click at 265,283<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 265,283">

11. 👁 watched, click at 233,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 233,553">

12. 👁 watched, 0.8 s after click at 233,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.8 s after click at 233,553">

13. 👁 watched, 1.5 s after click at 233,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.5 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
