# WakeUp · waking up

✅ **Holds.** After tapping Woke up, the receipt reads "Woke up" over "7:55 PM · Slept 21m" with Undo. The sleep ran 7:34 PM to 7:55 PM, which is 21 clock minutes. It offers −15m, −10m and −5m, and +5m is greyed out (the reader says "5 minutes later · button, disabled"). The sleep button behind the sheet reads "Start sleep · Awake since 7:55 PM". Home's first row reads "Awake" over "&lt;1m · 7:55 PM", which is the time now.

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

- a sleep whose start was moved back with the Edit sheet's nudges to 7:34 PM, about 20 minutes before Woke up was tapped at 7:55 PM

**Steps** (8)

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

6. after: click at 195,234<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 195,234">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="waking up: the final screen">
