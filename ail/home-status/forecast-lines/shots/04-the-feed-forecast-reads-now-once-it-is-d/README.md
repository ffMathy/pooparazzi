# ForecastLines · the feed forecast reads now once it is due

✅ **Holds.** Feed's second line reads "now" (with the upcoming icon), and the TalkBack list reads "next feed expected now · button". The logged feeds match the Given: 4 days ago at 08:00 and 11:00, 3 and 2 days ago at 08:00, 11:00 and 14:00, and one at 11:48 with the time now 14:58, which is 3h10m ago.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed forecast reads now once it is due
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then Feed's second line reads "now", spoken "next feed expected now"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds Thu 17 Dec 08:00 and 11:00; Fri 18 and Sat 19 Dec at 08:00, 11:00 and 14:00; a feed Mon 21 Dec 11:48 (3h10m before now, 14:58)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,526">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="the feed forecast reads now once it is due: the final screen">
