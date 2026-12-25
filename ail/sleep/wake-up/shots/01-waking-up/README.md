# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt read "Woke up" over "1:46 AM · Slept 21m", with Undo. That is the correct clock-minute count from the 1:25 AM start to 1:46 AM, because the phone's clock moved on a minute during setup. It offered −15m, −10m, −5m and +5m, with +5m dimmed and read out as "5 minutes later · button, disabled". With the receipt closed by Done, the sleep button reads "Start sleep" and Home reads "Awake", "&lt;1m · 1:46 AM" (screen reader: "Awake less than a minute, since 1:46 AM").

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
- a fresh US install with a running sleep logged as "sleep 20m to now", started Fri 25 Dec 1:25 AM and ended with Woke up at 1:46 AM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: scroll down at 600,130<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 600,130">

6. after: scroll up at 600,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll up at 600,130">

7. after: scroll down at 600,130<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 600,130">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="waking up: the final screen">
