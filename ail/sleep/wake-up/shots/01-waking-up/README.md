# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt read "Woke up" over "1:06 PM · Slept 20m" (asleep since 12:46 PM), with Undo. It offered −15m, −10m, −5m and +5m; +5m was dimmed and tapping it changed nothing. With the receipt closed, the sleep button reads "Start sleep" and Home reads "Awake", "&lt;1m · 1:06 PM", the time of waking.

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
- a running sleep started 20 minutes ago (12:46 PM, with the time now 1:06 PM), logged through the Logs box on a new US install

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="waking up: the final screen">
