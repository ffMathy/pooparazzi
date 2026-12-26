# ForecastLines · Feed says when the next feed is expected

✅ **Holds.** After logging a feed now (10:21 PM) with Just the time, Feed's second line reads "3h 00m", and the screen reader list reads "next feed in about 3 hours, around 1:21 AM", which is exactly 3 hours after 10:21 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed says when the next feed is expected
Given feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
And a feed logged now with Just the time
Then Feed's second line reads "3h 00m"
And it is spoken "next feed in about 3 hours, around" the time 3 hours from now
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds four days ago (Tue 22 Dec) at 8:00 AM and 11:00 AM
- feeds three days ago (Wed 23 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- feeds two days ago (Thu 24 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- a feed logged now (Sat 26 Dec, 10:21 PM) with Just the time

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, 3.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
