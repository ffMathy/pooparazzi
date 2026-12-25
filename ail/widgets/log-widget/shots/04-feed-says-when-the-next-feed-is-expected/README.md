# LogWidget · Feed says when the next feed is expected

✅ **Holds.** At 11:47 AM, right after logging a feed with Just the time, the 4×2 widget (358 × 208) shows Feed with "just now" over "3h 00m". The screen reader list reads it as "Log feed, Last feed just now, next feed expected around 2:45 PM". Three hours from 11:47 AM is 2:47 PM, which is 2:45 PM rounded to the nearest 5 minutes.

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
- a new US install with feeds logged at 8:00 AM and 11:00 AM four days ago (Mon 21 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Tue 22 Dec) and two days ago (Wed 23 Dec)
- a feed logged now (Fri 25 Dec, 11:47 AM) on Home with Just the time

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,496">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 85,553">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
