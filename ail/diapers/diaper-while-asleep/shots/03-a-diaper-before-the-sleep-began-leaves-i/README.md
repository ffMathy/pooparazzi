# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** After −15m then −10m the sheet's time was 2:08 PM, before the 2:13 PM start, and "Woke up will be logged too" was gone. After Save, Home's Lamp reads "Asleep" with "21m" since 2:13 PM, the sleep's start, and the sleep button reads "Woke up". The diaper row shows "Pee · 26m · 2:08 PM". The "Couldn't save" chip is the phone's missing Play services, as the control panel says.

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

- a running sleep started 20 minutes before now (2:13 PM), on a fresh US install
- a Pee diaper logged at 2:08 PM, before the sleep began

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 52,466<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,466">

5. after: click at 124,466<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,466">

6. after: click at 132,541<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 132,541">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
