# StartSleep · starting a sleep

✅ **Holds.** After tapping Start sleep, everything the scenario asks for is on screen. The receipt sheet shows "Sleep started" over "11:52 PM" (the time now), with Undo beside it. The nudges −15m, −10m, −5m and +5m sit in one row, with +5m dimmed and read as disabled ("5 minutes later · button, disabled"). Edit and Done are in the last row. The sleep button is read as "Woke up, end sleep · Asleep since 11:52 PM". The Lamp reads "Asleep", "just now", since 11:52 PM.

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

- a fresh install (New: US) with onboarding skipped, then one sleep started at 11:52 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="starting a sleep: the final screen">
