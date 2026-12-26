# ForecastLines · the feed forecast reads soon in its last minutes

✅ **Holds.** With the last feed at 7:23 PM shown as 2h 58m ago (watched screen 1), Feed's second line reads "soon" and the screen reader list says "next feed soon" (button). Both are still the same on the screen now, at 2h 59m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads soon in its last minutes
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then Feed's second line reads "soon", spoken "next feed soon"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Tue 22 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Wed 23 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM two days ago (Thu 24 Dec)
- a feed 2 hours 58 minutes ago (Sat 26 Dec, 7:23 PM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

5. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.2 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.2 s after click at 359,712">

8. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.2 s after click at 359,712">

9. 👁 watched, 10.2 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 10.2 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the feed forecast reads soon in its last minutes: the final screen">
