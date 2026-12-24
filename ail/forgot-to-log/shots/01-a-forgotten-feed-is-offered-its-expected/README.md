# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 2:40 PM (59 min ago), tapping Feed showed "Expected 3:10 PM" under the nudges, not picked: exactly 30 minutes after that feed. The Diaper sheet now open shows only the nudges, Pee, Poop and Save, with no Expected.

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

- typed “food 1d 14:00; food 1d 14:30; food 1d 1…”
- Food feeds at 14:00, 14:30 and 15:00 on each of the two days before today
- Food feeds at 14:00 and 14:30 three days ago
- Food today at 14:40, about an hour before the phone's time of 3:38 PM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 85,553">

5. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 85,553">

6. 👁 watched, type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 956,497<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 956,497">

9. after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496">

10. 👁 watched, click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, click at 52,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 52,712">

13. 👁 watched, 0.8 s after click at 52,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.8 s after click at 52,712">

14. 👁 watched, click at 233,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 233,553">

15. 👁 watched, 0.8 s after click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.8 s after click at 233,553">

16. 👁 watched, 1.5 s after click at 233,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.5 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
