# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** The Feed sheet (2:31 AM) opened during the running sleep (Asleep 20m, since 2:11 AM). It shows the row "Woke up will be logged too" right under the −15m/−10m/−5m/+5m nudges.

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
- a fresh US install with one running sleep, started 20 minutes ago at 2:11 AM (logged as "sleep 20m to now")

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
