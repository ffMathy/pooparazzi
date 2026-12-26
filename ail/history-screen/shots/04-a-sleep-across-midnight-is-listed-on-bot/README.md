# HistoryScreen · a sleep across midnight is listed on both days

✅ **Holds.** Yesterday (Fri 25 Dec) listed "Sleep · 4h 00m" over "Thu 10:00 PM – 2:00 AM" and counted "2h 00m" sleep. Two days ago is headed "Thu 24 Dec" alone, lists "Sleep · 4h 00m" over "10:00 PM – 2:00 AM" with no weekday, and counts "2h 00m" sleep.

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
- a sleep from Thu 24 Dec 10:00 PM (two days ago) to Fri 25 Dec 2:00 AM (yesterday), on a new US install with today Sat 26 Dec

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2d 22:00 to 1d 02:00” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2d 22:00 to 1d 02:00” at 620,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 2d 22:00 to 1d 02:00” at 620,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2d 22:00 to 1d 02:00” at 620,490">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 204,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 204,26">

8. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 204,26">

9. 👁 watched, click at 36,78<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 36,78">

10. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 36,78">

11. 👁 watched, click at 36,78<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 36,78">

12. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 36,78">

13. 👁 watched, 2.1 s after click at 36,78<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 36,78">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a sleep across midnight is listed on both days: the final screen">
