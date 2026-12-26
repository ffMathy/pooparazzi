# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** On the Diaper sheet, "Woke up will be logged too" showed at 9:50 AM and was gone after −15m and then −10m (9:25 AM, before the sleep's 9:30 AM start). After Save the sleep keeps running: the Lamp reads "Asleep", 21m, since 9:30 AM, and the sleep button reads "Woke up"; the diaper row reads Pee, 9:25 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper before the sleep began leaves it running
Given the Diaper sheet of a sleep that started 20 minutes ago
When the parent taps −15m and then −10m
Then "Woke up will be logged too" is gone
And after Save the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started 20 minutes ago (9:30 AM, still running), logged with "sleep 20m to now" on a new US phone
- a pee diaper at 9:25 AM, saved from the Diaper sheet after −15m and −10m

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 52,467<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,467">

5. after: click at 124,467<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,467">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
