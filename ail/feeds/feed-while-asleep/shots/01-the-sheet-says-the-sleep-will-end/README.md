# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** With a sleep running since 6:58 PM (started 20 minutes before the app's 7:18 PM start; Home reads "Asleep" 21m behind the sheet), one tap on Feed opened the Feed sheet at 7:19 PM, and it reads "Woke up will be logged too" with the wake icon directly under the nudges −15m, −10m, −5m, +5m.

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
- a running sleep started 20 minutes ago (Fri 25 Dec 18:58), logged on a new US install with "sleep 20m to now"

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 85,553">

6. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 85,553">

7. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 85,553">

8. 👁 watched, 3.1 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 85,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
