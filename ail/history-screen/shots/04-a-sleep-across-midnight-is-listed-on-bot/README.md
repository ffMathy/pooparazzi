# HistoryScreen · a sleep across midnight is listed on both days

✅ **Holds.** Yesterday (Tue 22 Dec) listed "Sleep · 4h 00m" over "Mon 10:00 PM – 2:00 AM" and counted "2h 00m" sleep, as seen on the previous step. Two days ago is headed "Mon 21 Dec" alone, lists "Sleep · 4h 00m" over "10:00 PM – 2:00 AM" and counts "2h 00m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep across midnight is listed on both days
Given a sleep from 10:00 PM two days ago to 2:00 AM yesterday
Then yesterday lists "Sleep · 4h 00m" over the start's short weekday, "10:00 PM – 2:00 AM", and counts "2h 00m" sleep
And two days ago, headed by its short date alone, lists "10:00 PM – 2:00 AM" and counts "2h 00m" sleep
```

**Test data**

- typed “sleep 2d 22:00 to 1d 02:00”
- a sleep from Mon 21 Dec 10:00 PM (two days ago) to Tue 22 Dec 2:00 AM (yesterday), on a new US install with today being Wed 23 Dec

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2d 22:00 to 1d 02:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2d 22:00 to 1d 02:00” at 630,490">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 2d 22:00 to 1d 02:00” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2d 22:00 to 1d 02:00” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. 👁 watched, 0.6 s after click at 36,79<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 36,79">

8. 👁 watched, 1.1 s after click at 36,79<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 36,79">

9. 👁 watched, click at 36,79<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 36,79">

10. 👁 watched, 0.6 s after click at 36,79<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 36,79">

11. 👁 watched, 1.1 s after click at 36,79<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 36,79">

12. 👁 watched, 1.6 s after click at 36,79<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 36,79">

**The screen it ended on**, after: click at 36,79

<img src="final.png" width="512" alt="a sleep across midnight is listed on both days: the final screen">
