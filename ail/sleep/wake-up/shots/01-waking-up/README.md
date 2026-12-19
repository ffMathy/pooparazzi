# WakeUp · waking up

✅ **Holds.** After tapping Woke up, the receipt reads "Woke up" over "10:55 AM · Slept 21m" (the sleep ran from 10:34 to 10:55, 21 clock minutes), with Undo. It offers the nudges −15m, −10m, −5m and +5m, and +5m is disabled. The sleep button reads "Start sleep · Awake since 10:55 AM". Home shows "Awake" with "&lt;1m · 10:55 AM".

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

- a sleep whose start was moved back to 10:34 AM, ended with Woke up at 10:55 AM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,234<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,234">

3. after: click at 52,234<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,234">

4. after: click at 52,234<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,234">

5. after: click at 52,234<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,234">

6. after: click at 233,614<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,614">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="waking up: the final screen">
