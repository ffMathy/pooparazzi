# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** I opened the Diaper sheet on a sleep that started 20 minutes earlier (5:14 AM) and tapped −15m then −10m, which set the change to 5:09 AM. At that time the "Woke up will be logged too" note was gone from the sheet. After Save, Home's Lamp still reads "Asleep" with 21 m since 5:14 AM, the sleep button reads "Woke up", and the diaper row reads 26m · 5:09 AM. The "Couldn't save" banner is there because the phone has no Play services, as the test panel says.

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

- a running sleep started 20 minutes before now (5:14 AM), logged with 'sleep 20m to now' on a new US install
- a pee diaper at 5:09 AM, logged through the Diaper sheet after −15m and −10m

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 53,466<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 53,466">

5. after: click at 124,466<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,466">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
