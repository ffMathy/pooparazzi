# ForecastLines · Feed says when the next feed is expected

✅ **Holds.** Feed's second line reads "3h 00m" and is spoken "next feed in about 3 hours, around 3:55 AM", 3 hours after the feed logged now at 12:55 AM.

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
- feeds at 8:00 and 11:00 four days ago, and at 8:00, 11:00 and 14:00 three and two days ago (US install)
- a feed logged now (12:55 AM) with Just the time

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
