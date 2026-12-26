# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** After −15m and then −10m the Diaper sheet's time was 4:00 AM, before the sleep's 4:05 AM start, and "Woke up will be logged too" was gone. After Save, Home's Lamp reads "Asleep" 20m since 4:05 AM, the sleep button reads "Woke up", and the diaper row reads Pee, 25m, 4:00 AM.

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

- a running sleep started 20 minutes ago (4:05 AM, with the phone's time at 4:25 AM)
- a pee diaper saved at 4:00 AM, 5 minutes before the sleep began

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 233,553">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 52,467<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,467">

6. after: click at 124,467<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 124,467">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,647">

9. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
