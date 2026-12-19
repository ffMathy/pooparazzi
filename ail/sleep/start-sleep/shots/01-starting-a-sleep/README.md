# StartSleep · starting a sleep

✅ **Holds.** After tapping Start sleep, the receipt reads "Sleep started" over "10:52 AM", with Undo on the right. It offers −15m, −10m, −5m and +5m, then Edit and Done. +5m is dimmed, and the screen reader reads it as "5 minutes later · button, disabled". The sleep button now reads "Woke up, end sleep · Asleep since 10:52 AM". The Lamp reads "Asleep", "just now", since 10:52 AM.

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

- a sleep started at 10:52 AM by tapping Start sleep on Home

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,647<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,647">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="starting a sleep: the final screen">
