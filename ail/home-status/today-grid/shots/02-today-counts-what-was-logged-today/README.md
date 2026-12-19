# TodayGrid · Today counts what was logged today

✅ **Holds.** Today reads "1" feed, "1" pee, "1" poop and "20m" sleep, with the sleep still running since 3:46 PM. The screen reader reads "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today counts what was logged today
Given a feed logged now with Just the time, a diaper with Pee and Poop logged now, then a sleep that started 20 minutes ago and still runs
Then Today reads "1" "feed", "1" "pee", "1" "poop" and the running sleep's clock minutes ("20m")
And it is spoken "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep"
```

**Test data**

- a feed logged at 4:05 PM with Just the time
- a diaper with Pee and Poop logged at 4:06 PM
- a sleep started at 4:06 PM and moved back to 3:46 PM (−15m, −5m), still running

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 87,566<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 87,566">

6. after: click at 231,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 231,566">

7. after: click at 235,648<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 235,648">

8. after: click at 52,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,591">

**The screen it ended on**, after: click at 196,591

<img src="final.png" width="512" alt="Today counts what was logged today: the final screen">
