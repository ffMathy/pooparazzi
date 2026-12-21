# TodayGrid · Today counts what was logged today

✅ **Holds.** Today reads "1" over "feed", "1" over "pee", "1" over "poop" and "20m" over "sleep", matching the running sleep's 20 m on the Lamp. TalkBack reads "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep · button".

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
- a new US install with a feed (just the time) at 19:24, a pee+poop diaper at 19:24 and a sleep running since 19:04, all on Mon 21 Dec

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now; pee+poop now; sleep 20m to now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now; pee+poop now; sleep 20m to now” at 640,519">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="Today counts what was logged today: the final screen">
