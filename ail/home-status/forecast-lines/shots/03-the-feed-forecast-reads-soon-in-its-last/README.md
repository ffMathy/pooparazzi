# ForecastLines · the feed forecast reads soon in its last minutes

✅ **Holds.** Feed's second line shows "soon" (with the upcoming icon), and the TalkBack list reads "next feed soon · button". Last fed reads 2h 58m at 12:00 PM, and the log lists feeds on Thu 17 at 08:00 and 11:00, and on Fri 18 and Sat 19 at 08:00, 11:00 and 14:00.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads soon in its last minutes
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then Feed's second line reads "soon", spoken "next feed soon"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 and 11:00 four days ago (Thu 17 Dec)
- feeds at 8:00, 11:00 and 14:00 three and two days ago (Fri 18 and Sat 19 Dec)
- a feed at 12:00 today, 2h58m before now (Mon 21 Dec 14:58)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,525">

**The screen it ended on**, after: click at 363,711

<img src="final.png" width="512" alt="the feed forecast reads soon in its last minutes: the final screen">
