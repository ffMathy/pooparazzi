# StatisticsScreen · today so far until a whole day is logged

✅ **Holds.** After New: US with only 'feed now' logged (Sun 20 Dec 03:53, just the time) and Statistics opened from Home, the Feeds card reads "1.0". The footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: today so far until a whole day is logged
Given a feed logged now with Just the time, and nothing before it
When the parent opens Statistics
Then Feeds reads "1.0" and the footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."
```

**Test data**

- typed “feed now”
- a fresh US install with one feed (just the time) logged now, Sun 20 Dec 03:53, and nothing before it

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed now” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed now” at 640,526">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="today so far until a whole day is logged: the final screen">
