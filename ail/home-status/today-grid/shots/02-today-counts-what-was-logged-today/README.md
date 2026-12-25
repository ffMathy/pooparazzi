# TodayGrid · Today counts what was logged today

✅ **Holds.** With the feed, the Pee and Poop diaper and the running sleep (since 11:14 PM, now 11:34 PM) logged, Today reads "1 feed", "1 pee", "1 poop" and "20m sleep", matching the Lamp's 20m. The screen reader list says "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep". A minute later both moved on to 21 minutes, as a running sleep should.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today counts what was logged today
Given a feed logged now with Just the time, a diaper with Pee and Poop logged now, then a sleep that started 20 minutes ago and still runs
Then Today reads "1" "feed", "1" "pee", "1" "poop" and the running sleep's clock minutes ("20m")
And it is spoken "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep"
```

**Test data**

- typed “feed now; pee+poop now; sleep 20m to now”
- a feed logged now (11:34 PM) with just the time
- a diaper with Pee and Poop logged now (11:34 PM)
- a sleep started 20 minutes ago (11:14 PM), still running

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now; pee+poop now; sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now; pee+poop now; sleep 20m to now” at 630,496">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, 10.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 10.1 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Today counts what was logged today: the final screen">
