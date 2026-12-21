# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** With a sleep started at 2:12 PM (logged as 'sleep 20m to now'), tapping Diaper opened the Diaper sheet at 2:32 PM. It reads "Woke up will be logged too" directly under the −15m/−10m/−5m/+5m nudges, and the screen reader lists it after the nudge buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Diaper sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Diaper
Then the Diaper sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- typed “sleep 20m to now”
- a fresh US install with one sleep logged from 20 minutes ago (Mon 21 Dec 14:12), still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the Diaper sheet says the sleep will end: the final screen">
