# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** With a sleep running since 12:10 AM (logged 20 minutes before 12:30), tapping Diaper opened the Diaper sheet. It reads "Woke up will be logged too" on the line right under the −15m/−10m/−5m/+5m nudges.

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
- a newly installed app (New: US) with a sleep started 20 minutes ago and still running (Sun 20 Dec 00:10)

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
