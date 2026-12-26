# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 9:04 PM and the time 10:04 PM, tapping Feed showed the chip "Expected 9:35 PM" under the nudges (30 minutes after that feed, to the nearest 5 minutes), outlined and not picked. The Diaper sheet, open now, shows only the nudges, Pee, Poop, Save and Cancel, with no Expected.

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

- typed “food 3d 21:00; food 3d 21:30; food 2d 2…”
- Food logged at 21:00 and 21:30 three days ago
- Food logged at 21:00, 21:30 and 22:00 two days ago
- Food logged at 21:00, 21:30 and 22:00 yesterday
- Food logged an hour ago today (9:04 PM, with the phone's time at 10:04 PM)

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 640,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 640,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,553">

9. 👁 watched, click at 265,283<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 265,283">

10. 👁 watched, 0.7 s after click at 265,283<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 265,283">

11. 👁 watched, 1.2 s after click at 265,283<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 265,283">

12. 👁 watched, click at 233,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 233,553">

13. 👁 watched, 0.6 s after click at 233,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 233,553">

14. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 233,553">

15. 👁 watched, 1.6 s after click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
