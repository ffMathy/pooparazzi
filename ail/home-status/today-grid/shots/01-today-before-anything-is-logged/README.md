# TodayGrid · Today before anything is logged

✅ **Holds.** On a new install with nothing logged, Home's Today reads "0" feeds, "0" pee, "0" poop and "&lt;1m" sleep, and the screen reader list reads "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep" (as a button).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today before anything is logged
Given a new install
Then Today reads "0" feeds, "0" pee, "0" poop and "<1m" sleep
And it is spoken "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,453">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="Today before anything is logged: the final screen">
