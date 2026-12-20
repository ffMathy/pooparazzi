# WakeUp · waking up

✅ **Holds.** After tapping Woke up, the receipt reads "Woke up" over "2:11 AM · Slept 20m" (sleep 01:51 to 02:11) with Undo. It offers nudges −15m, −10m, −5m and +5m, and +5m is disabled. The sleep button reads "Start sleep · Awake since 2:11 AM". Home's row under the Lamp reads "Awake" over "&lt;1m · 2:11 AM".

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
- a fresh US install with one sleep logged from Sun 20 Dec 01:51, still running at 02:11

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="waking up: the final screen">
