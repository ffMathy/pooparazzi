# WakeUp · waking up

✅ **Holds.** The receipt reads "Woke up" over "2:00 PM · Slept 20m" (now is 2:00 PM; the sleep ran from 1:40 PM to 2:00 PM), with Undo. It offers −15m, −10m, −5m and +5m; +5m is greyed out and can't be tapped (the close-up shows it dimmed). The screen reader lists the sleep button as "Start sleep · Awake since 2:00 PM". Home's row reads "Awake" over "&lt;1m · 2:00 PM", which is since the time now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up
Given a sleep that started 20 minutes ago
When the parent taps Woke up
Then the receipt reads "Woke up" over the time now and how long the baby slept in clock minutes ("Slept 20m" from 4:20 PM to 4:40 PM), with Undo
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And the sleep button reads "Start sleep"
And Home reads "Awake" since the time now
```

**Test data**

- typed “sleep 20m to now”
- a fresh US install with one sleep logged from 1:40 PM, still running at the 2:00 PM clock ("sleep 20m to now"), then ended with Woke up

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="waking up: the final screen">
