# LogWidget · Feed says when the next feed is expected

✅ **Holds.** At 3:17 AM the 4×2 widget (358 × 208) shows Feed with "just now" over "3h 00m", and the screen reader list reads "Log feed, Last feed just now, next feed expected around 6:20 AM": 3 hours from now is 6:17 AM, rounded up to 5 minutes as the node's estimate rule says.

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
- feeds four days ago (Tue 22 Dec) at 8:00 AM and 11:00 AM
- feeds three days ago (Wed 23 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- feeds two days ago (Thu 24 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- a feed logged now (Sat 26 Dec, 3:17 AM) with Just the time

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,490">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 85,553">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
