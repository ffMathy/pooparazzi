# ForecastLines · the feed forecast reads now once it is due

✅ **Holds.** With the last feed 3 h 10 m ago (2:44 PM), the Feed button's second line reads "now", and the screen reader list reads "next feed expected now · button" for it, as the scenario states.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads now once it is due
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then Feed's second line reads "now", spoken "next feed expected now"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Wed 23 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Thu 24 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM two days ago (Fri 25 Dec)
- a feed 3 hours 10 minutes ago (Sun 27 Dec, 2:44 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

**The screen it ended on**, after: scroll down at 620,110

<img src="final.png" width="512" alt="the feed forecast reads now once it is due: the final screen">
