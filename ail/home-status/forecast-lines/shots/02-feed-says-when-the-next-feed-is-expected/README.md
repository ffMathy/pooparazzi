# ForecastLines · Feed says when the next feed is expected

✅ **Holds.** After New: US with the logged feeds (4d 08:00, 11:00; 3d and 2d 08:00, 11:00, 14:00; now), Feed's second line reads "3h 00m". The screen reader list reads "next feed in about 3 hours, around 8:54 AM", and the last feed was 5:54 AM, so that is 3 hours from now.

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
- feeds 4 days ago at 8:00 and 11:00, 3 and 2 days ago at 8:00, 11:00 and 14:00, and one logged now (Sun 20 Dec 05:54)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,519">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="Feed says when the next feed is expected: the final screen">
