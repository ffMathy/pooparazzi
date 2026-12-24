# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** On the Diaper sheet, after −15m and then −10m the time read 3:09 PM (before the sleep's 3:14 PM start) and "Woke up will be logged too" was gone. After Save, Home's Lamp still reads "Asleep", 21m, since 3:14 PM, the sleep button reads "Woke up", and the diaper row reads "Pee" at 3:09 PM.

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

- a running sleep started 20 minutes ago (3:14 PM, with the phone at 3:34 PM), logged through New: US with "sleep 20m to now"
- a Pee diaper saved at 3:09 PM, 5 minutes before the sleep began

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
