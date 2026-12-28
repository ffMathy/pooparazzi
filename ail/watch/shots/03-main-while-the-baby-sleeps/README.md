# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 6:32 PM, Main at 6:42 read "Asleep 10m" in the title and "Woke up" over the history icon and 10m on the edge button. Now, at 6:44, the title reads "Asleep 12m", spoken "Asleep, 12 minutes, since 6:32 PM". The edge button reads "Woke up" over the history icon and "12m", spoken "Woke up, end sleep", in the state "Asleep since 6:32 PM". The duration follows the clock minutes since the start. The 11m reading itself was not seen on the watch: after the 1 min pass its whole screen, clock included, stayed at 6:42 until Main was reopened at 6:44.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- typed “sleep 10m to now”
- a running sleep started 10 minutes ago (6:32 PM), logged on a new install through the phone's Logs box as "sleep 10m to now"

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: let 10 min pass<br>
   <img src="step-03.png" width="512" alt="step 3: after: let 10 min pass">

4. after: click at 494,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 494,712">

5. after: type “sleep 10m to now” at 630,444<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 10m to now” at 630,444">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: click at 951,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 951,712">

8. after: click at 494,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 494,712">

9. after: click at 951,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 951,712">

**The screen it ended on**, after: click at 227,517

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
