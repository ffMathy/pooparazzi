# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 6:00 PM (10 minutes before), Main's title line read "Asleep 10m" on the watched screens and then "Asleep 11m" once the minute turned, spoken "Asleep, 11 minutes, since 6:00 PM". The sleep edge button reads "Woke up" over the history icon and the same duration (10m, then 11m), spoken "Woke up, end sleep" with the state "Asleep since 6:00 PM". Not part of this scenario: the time text at the top still showed 6:10 when the durations had already turned to 11m.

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

- a running sleep started on the watch at 6:10 PM, with its start set back 10 minutes to 6:00 PM using -5m twice
- a food feed at 6:09 PM and a pee diaper at 6:10 PM, already logged from an earlier scenario

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 228,191<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 228,191">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,508">

7. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,508">

8. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,508">

9. 👁 watched, wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 1.5 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
