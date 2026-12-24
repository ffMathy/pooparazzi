# ForecastLines · the feed forecast reads soon in its last minutes

✅ **Holds.** With the last feed 2 h 58 m ago (1:00 PM, now 3:58 PM) and the feeds four, three and two days ago logged, Feed's second line reads "soon" and the screen reader list reads "next feed soon · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads soon in its last minutes
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then Feed's second line reads "soon", spoken "next feed soon"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Sun 20 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Mon 21 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM two days ago (Tue 22 Dec)
- a feed 2 hours 58 minutes ago (Thu 24 Dec, 1:00 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the feed forecast reads soon in its last minutes: the final screen">
