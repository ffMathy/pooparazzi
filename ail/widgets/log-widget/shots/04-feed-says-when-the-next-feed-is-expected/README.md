# LogWidget · Feed says when the next feed is expected

✅ **Holds.** On the 4×2 widget (358 × 208), Feed reads "just now" over "3h 00m". The screen reader list speaks it as "Log feed, Last feed just now, next feed expected around 12:45 AM". The phone shows 9:46 PM, and 3 hours later is 12:46 AM, which is 12:45 AM rounded to 5 minutes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed says when the next feed is expected
Given feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
And a feed logged now with Just the time, and a 4×2 widget
Then the widget's Feed reads the clock minutes since the feed ("just now" within its minute) over "3h 00m"
And it is spoken "Log feed, Last feed just now, next feed expected around" the time 3 hours from now, rounded to 5 minutes
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Wed 23 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Thu 24 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM two days ago (Fri 25 Dec)
- a feed logged in the app with Just the time at about 9:46 PM on Sun 27 Dec

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,444">

3. 👁 watched, 3.1 s after click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 357,712">

4. 👁 watched, 6.1 s after click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 357,712">

5. 👁 watched, click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 26,27">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 85,553">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,712">

11. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,712">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
