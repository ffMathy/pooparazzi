# WakeUp · waking up

✅ **Holds.** After one tap on Woke up at 3:02 PM, the receipt reads "Woke up" over "3:02 PM · Slept 20m" (sleep started 2:42 PM), with Undo. It offers −15m, −10m, −5m and +5m; +5m is greyed and announced as "5 minutes later · button, disabled". The sleep button behind the receipt is announced as "Start sleep · Awake since 3:02 PM · button", and Home reads "Awake" with "&lt;1m · 3:02 PM".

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
- a running sleep that started 20 minutes ago (Thu 24 Dec 14:42, with the time now 15:02), logged on a fresh US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,641">

6. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,641">

7. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,641">

8. 👁 watched, scroll down at 600,130<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 600,130">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. after: scroll up at 600,130<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 600,130">

**The screen it ended on**, after: scroll down at 600,130

<img src="final.png" width="512" alt="waking up: the final screen">
