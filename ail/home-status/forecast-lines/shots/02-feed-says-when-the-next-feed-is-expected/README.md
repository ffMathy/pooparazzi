# ForecastLines · Feed says when the next feed is expected

✅ **Holds.** After New with the logged feeds, Feed's second line reads "3h 00m", and the screen reader reads "next feed in about 3 hours, around 6:14 AM". The last feed was at 3:14 AM, so that is 3 hours from now.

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
- feeds (just the time) Wed 16 Dec at 08:00 and 11:00; Thu 17 and Fri 18 Dec at 08:00, 11:00 and 14:00; and one now, Sun 20 Dec 03:14

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,519">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
