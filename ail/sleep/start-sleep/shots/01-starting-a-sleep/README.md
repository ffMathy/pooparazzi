# StartSleep · starting a sleep

✅ **Holds.** After tapping Start sleep, the bottom sheet reads "Sleep started" over "1:57 PM" (the time now), with Undo at the end of that row. It offers −15m, −10m, −5m and +5m, then Edit and Done. +5m is dimmed, so it can't be tapped. The screen reader lists the sleep button as "Woke up, end sleep · Asleep since 1:57 PM". The Lamp reads "Asleep" with "just now" over 1:57 PM.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="starting a sleep: the final screen">
