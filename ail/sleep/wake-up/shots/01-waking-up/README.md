# WakeUp · waking up

✅ **Holds.** After one tap on Woke up at 10:41 PM, with a sleep running since 10:21 PM, the receipt read "Woke up" over "10:41 PM · Slept 20m", with Undo and the nudges −15m, −10m, −5m and +5m. +5m was dimmed, and tapping it changed nothing (still 10:41 PM · Slept 20m). With the receipt closed by Done, the sleep button reads "Start sleep" and Home reads "Awake" 1m · 10:41 PM, the time of the tap.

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
- a fresh US install with a running sleep started 20 minutes ago (10:21 PM), logged with "sleep 20m to now"
- that sleep ended with Woke up at 10:41 PM

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 160,642<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,642">

6. 👁 watched, 1.1 s after click at 160,642<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,642">

7. 👁 watched, 2.1 s after click at 160,642<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,642">

8. 👁 watched, scroll down at 630,120<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 630,120">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. after: scroll up at 630,120<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 630,120">

11. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 234,647">

12. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 234,647">

13. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="waking up: the final screen">
