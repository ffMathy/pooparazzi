# WakeUp · waking up

✅ **Holds.** With a sleep running since 6:38 AM, tapping Woke up at 6:59 AM brought up the receipt "Woke up" over "6:59 AM · Slept 21m", which is the correct count of clock minutes from 6:38 to 6:59 (the clock passed a minute during setup), with Undo. It offered −15m, −10m, −5m and +5m, with +5m dimmed; tapping +5m changed nothing. After closing the receipt with Done, the sleep button reads "Start sleep" and Home reads "Awake", "&lt;1m · 6:59 AM".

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
- a running sleep started 20 minutes before the app was set up (Fri 25 Dec 6:38 AM), logged through the Logs box as "sleep 20m to now" on a new US phone

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,641">

5. after: scroll down at 600,130<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 600,130">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="waking up: the final screen">
