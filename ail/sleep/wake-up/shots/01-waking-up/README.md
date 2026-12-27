# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt reads "Woke up" over "9:24 PM · Slept 21m" with Undo. The sleep started at 9:03 PM, so 21m is the correct count of clock minutes (setup took the clock from 9:23 to 9:24). It offers −15m, −10m, −5m and +5m, and +5m is dimmed and read as "5 minutes later · button, disabled". The sleep button read "Start sleep" in the first screen watched after the tap; the receipt now covers it. Home reads "Awake", &lt;1m · 9:24 PM.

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
- a running sleep started 20 minutes before the app was set up (Sat 26 Dec 21:03), logged with "sleep 20m to now" on a new US phone

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 160,641">

5. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 160,641">

6. 👁 watched, scroll down at 600,120<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, scroll down at 600,120">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="waking up: the final screen">
