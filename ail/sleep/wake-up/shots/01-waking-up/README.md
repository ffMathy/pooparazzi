# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt reads "Woke up" over "5:02 AM · Slept 21m", which is right in clock minutes for a sleep from 4:41 to 5:02 AM (a minute passed during setup), with Undo. It offers −15m, −10m, −5m and a dimmed +5m; tapping +5m changed nothing. The sleep button reads "Start sleep" (in the screen reader list, as the receipt covers it), and Home reads "Awake", &lt;1m, since 5:02 AM.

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
- a fresh US install with a running sleep started 20 minutes ago (4:41 AM, phone time 5:01 AM), logged through the Logs box as "sleep 20m to now"
- that sleep ended with Woke up at 5:02 AM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,27">

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: scroll down at 600,130<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 600,130">

**The screen it ended on**, after: click at 267,592

<img src="final.png" width="512" alt="waking up: the final screen">
