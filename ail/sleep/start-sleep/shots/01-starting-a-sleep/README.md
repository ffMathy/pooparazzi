# StartSleep · starting a sleep

✅ **Holds.** After tapping Start sleep, the receipt reads "Sleep started" over "2:10 PM" (the time now), with Undo at the end. It offers −15m, −10m, −5m and +5m, then Edit and Done. +5m is dimmed, and the screen reader reads it as "5 minutes later · button, disabled". The sleep button now reads "Woke up, end sleep · Asleep since 2:10 PM". The Lamp shows "Asleep" and "just now" since 2:10 PM. The receipt's buttons were disabled only during its first moment, which matches the 500 ms guard.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 159,641">

6. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,641">

7. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="starting a sleep: the final screen">
