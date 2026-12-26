# WokeUpNotification · an Earlier offset moves the wake-up

✅ **Holds.** After one tap on −10m, the notification changed from "Woke up at 8:40 AM" / "Slept 21m · 8:19 AM – 8:40 AM" to "Woke up at 8:30 AM" / "Slept 11m · 8:19 AM – 8:30 AM": the wake-up is 10 minutes earlier and the sleep 10 minutes shorter. Its buttons read "−5m", "✓ −10m" and "−15m" (drawn by the system in capitals, as the look section states).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an Earlier offset moves the wake-up
Given the woke-up notification of a sleep that started 20 minutes ago
When the parent taps −10m on it
Then it reads "Woke up at" 10 minutes before the tap, and "Slept" 10 minutes less
And its buttons read "−5m", "✓ −10m" and "−15m"
```

**Test data**

- a running sleep started 20 minutes before now (8:19 AM), logged on a fresh US install
- notifications allowed through the app's Settings
- the sleep ended with Woke up on its notification at 8:40 AM (Slept 21m)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 258,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 258,712">

4. after: click at 53,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 53,712">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

7. after: click at 159,188<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,188">

8. after: click at 281,116<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 281,116">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 286,114<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 286,114">

12. after: wait 2 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 2 s">

13. after: click at 286,114<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 286,114">

**The screen it ended on**, after: click at 113,201

<img src="final.png" width="512" alt="an Earlier offset moves the wake-up: the final screen">
