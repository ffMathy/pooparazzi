# StartSleep · starting a sleep

✅ **Holds.** After one tap on Start sleep, the receipt reads "Sleep started" over 10:55 PM (the time now) with Undo. It offers −15m, −10m, −5m and +5m, then Edit and Done. +5m is dimmed, and tapping it changed nothing: the time stayed 10:55 PM with no "was". The screen reader list named the sleep button "Woke up" behind the receipt. The Lamp read "Asleep", "just now", since 10:55 PM right after the tap, and reads 1m now that the minute has turned.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- a sleep started at 10:55 PM by tapping Start sleep on a freshly installed app with no other logs

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. 👁 watched, 1.2 s after click at 160,641<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.2 s after click at 160,641">

5. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 160,641">

6. 👁 watched, click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,378">

7. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 159,378">

8. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,378">

9. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 159,378">

10. 👁 watched, scroll down at 640,130<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 640,130">

11. after: click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,641">

12. 👁 watched, 0.6 s after click at 267,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 267,592">

13. 👁 watched, 1.1 s after click at 267,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 267,592">

**The screen it ended on**, after: click at 267,592

<img src="final.png" width="512" alt="starting a sleep: the final screen">
