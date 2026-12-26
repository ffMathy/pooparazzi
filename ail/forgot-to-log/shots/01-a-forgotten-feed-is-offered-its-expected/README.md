# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With the last Food at 2:35 PM and the time about 3:33 PM, tapping Feed showed "Expected 3:05 PM" under the nudges, exactly 30 minutes after that feed, outlined with the clock icon and not picked. The Diaper sheet, open now at 3:34 PM, shows only the nudges, Pee, Poop, Cancel and Save, with no Expected. In an earlier try, with Food logged 60 minutes ago and shown as 2:32 PM, the sheet also offered "Expected 3:05 PM"; the seconds of that feed were not visible, so I repeated it with an exact 2:35 PM feed.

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

- typed “food 1d 14:30; food 1d 15:00; food 1d 1…”
- Food yesterday (Fri 25 Dec) at 14:30, 15:00 and 15:30
- Food two days ago (Thu 24 Dec) at 14:30, 15:00 and 15:30
- Food three days ago (Wed 23 Dec) at 14:30 and 15:00
- Food today (Sat 26 Dec) at 14:35, about an hour before the tap on Feed

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 85,553">

5. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 85,553">

6. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 85,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

9. after: click at 957,497<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 957,497">

10. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

11. 👁 watched, click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 85,553">

12. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 85,553">

13. 👁 watched, click at 265,283<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 265,283">

14. 👁 watched, click at 233,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 233,553">

15. 👁 watched, 0.8 s after click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.8 s after click at 233,553">

16. 👁 watched, 1.5 s after click at 233,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.5 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
