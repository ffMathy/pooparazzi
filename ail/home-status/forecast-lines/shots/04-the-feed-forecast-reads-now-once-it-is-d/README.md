# ForecastLines · the feed forecast reads now once it is due

✅ **Holds.** With the last feed at 5:53 PM (3h 10m ago when logged, now showing 3h 11m), Feed's second line reads "now" and the screen reader list reads "next feed expected now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads now once it is due
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then Feed's second line reads "now", spoken "next feed expected now"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Sun 20 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Mon 21 Dec) and two days ago (Tue 22 Dec)
- a feed 3 hours 10 minutes ago (5:53 PM, Thu 24 Dec)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, wait 8 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 8 s">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. 👁 watched, 5.2 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 5.2 s after click at 359,712">

10. 👁 watched, 10.2 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 10.2 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the feed forecast reads now once it is due: the final screen">
