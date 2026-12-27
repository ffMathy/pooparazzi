# LogWidget · Feed says when the next feed is expected

✅ **Holds.** At 2:02 AM, just after logging a feed with Just the time, the 4×2 widget (358 × 208) shows Feed with "just now" over "3h 00m". It is spoken "Log feed, Last feed just now, next feed expected around 5:00 AM", which is 3 hours from now (about 5:02 AM) rounded to the nearest 5 minutes.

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
- feeds on Wed 23 Dec (four days ago) at 8:00 AM and 11:00 AM
- feeds on Thu 24 Dec (three days ago) at 8:00 AM, 11:00 AM and 2:00 PM
- feeds on Fri 25 Dec (two days ago) at 8:00 AM, 11:00 AM and 2:00 PM
- a feed logged now (Sun 27 Dec, about 2:02 AM) with Just the time

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 85,553">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

**The screen it ended on**, after: click at 161,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
