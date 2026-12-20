# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** With a sleep running since 05:13 (20 minutes before now, 05:33), tapping Diaper opened the Diaper sheet, which reads "Woke up will be logged too" right under the −15m/−10m/−5m/+5m nudges.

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
- a fresh US install with a sleep started 20 minutes ago (Sun 20 Dec 05:13), still running

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. 👁 watched, 0.6 s after click at 233,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 233,553">

5. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 233,553">

6. 👁 watched, 1.6 s after click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 233,553">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="the Diaper sheet says the sleep will end: the final screen">
