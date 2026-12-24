# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** On the Diaper sheet, "Woke up will be logged too" was shown at 2:18 AM and still at 2:03 AM after −15m, and was gone after −10m at 1:53 AM, before the sleep's start at 1:58 AM. After Save, Home's Lamp still reads "Asleep", 21m, since 1:58 AM, the sleep button reads "Woke up", and the diaper row reads Pee at 1:53 AM.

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

- a running sleep that started 20 minutes ago (1:58 AM, now 2:18 AM), logged on a fresh US install
- a pee diaper at 1:53 AM, 5 minutes before the sleep began, saved from the Diaper sheet

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 52,466<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,466">

5. after: click at 124,466<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,466">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
