# Watch · main while the baby sleeps

✅ **Holds.** The sleep start was set to 8:18 PM, 10 minutes before the sleep was logged at 8:28 PM. The minute had turned by the time Main showed, so at 8:29 the title line reads "Asleep 11m", the scenario's value once the minute turns; "Asleep 10m" itself was not seen on Main. The title is spoken "Asleep, 11 minutes, since 8:18 PM". The sleep edge button reads "Woke up" over the history icon and "11m", spoken "Woke up, end sleep" with the state "Asleep since 8:18 PM".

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

- a running sleep started on the watch at 8:28 PM, its start moved 10 minutes earlier to 8:18 PM on the time screen

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,381<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,381">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 228,191<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,191">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,508">

9. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 227,508">

10. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
