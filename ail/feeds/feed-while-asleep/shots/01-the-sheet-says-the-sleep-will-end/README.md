# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** With a sleep running since 4:54 PM (Home behind the sheet reads "Asleep 20 m"), tapping Feed opened the Feed sheet at 5:14 PM, and it reads "Woke up will be logged too" directly under the nudges −15m, −10m, −5m and +5m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Feed
Then the Feed sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- typed “sleep 20m to now”
- a running sleep started 20 minutes ago (Sun 27 Dec 16:54, now 17:14), logged on a fresh US install

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,444">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
