# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt reads "Woke up" over "9:57 AM · Slept 20m" (asleep since 9:37 AM, now 9:57 AM), with Undo. It offers −15m, −10m, −5m and +5m; +5m is dimmed and the screen reader list reads "5 minutes later · button, disabled". The first watched screen after the tap showed the sleep button as "Start sleep", and Home reads "Awake", "&lt;1m · 9:57 AM".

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
- a running sleep started 20 minutes ago (Thu 24 Dec 9:37 AM), logged on a new US install with "sleep 20m to now"

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 159,641">

5. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,641">

6. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 159,641">

7. 👁 watched, scroll down at 640,130<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, scroll down at 640,130">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="waking up: the final screen">
