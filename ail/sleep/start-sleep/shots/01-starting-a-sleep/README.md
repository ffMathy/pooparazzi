# StartSleep · starting a sleep

✅ **Holds.** After tapping Start sleep, the receipt shows the moon icon, "Sleep started" over "6:25 PM", and Undo at the end of the row. The next row has the nudges −15m, −10m, −5m and +5m, and the last row has Edit and Done. +5m is dimmed as a nudge that can't be tapped (also clear in the close-up). The screen reader lists the sleep button as "Woke up, end sleep · Asleep since 6:25 PM". The Lamp reads "Asleep" and "just now", with 6:25 PM under it, and TalkBack confirms "Asleep, less than a minute, since 6:25 PM".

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

- a sleep started at 6:25 PM from Home, with the baby awake before

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="starting a sleep: the final screen">
