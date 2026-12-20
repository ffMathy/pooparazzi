# ForecastLines · the feed forecast reads soon in its last minutes

✅ **Holds.** After New: US with the Given logs, Feed's second line under its label reads "soon" with the upcoming icon, and the screen reader list reads "next feed soon · button". The Logged line shows feeds Wed 16, Thu 17 and Fri 18 Dec at 08:00, 11:00 and 14:00 (four days ago only 08:00 and 11:00) and a feed Sun 20 Dec 00:17, 2h 58m before now (03:15).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads soon in its last minutes
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then Feed's second line reads "soon", spoken "next feed soon"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 and 11:00 four days ago, and at 8:00, 11:00 and 14:00 three and two days ago
- a feed 2 hours 58 minutes ago (12:17 AM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,526">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="the feed forecast reads soon in its last minutes: the final screen">
