# StartSleep · nudging the start earlier

✅ **Holds.** After one tap on −15m and one on −5m, the receipt "Sleep started" reads "8:54 AM · was 9:14 AM", 20 minutes before the logged start. The Lamp reads "Asleep", "21m", since 8:54 AM. It read 16m after the −15m tap (8:59 AM), so the minute had already turned to 9:15, and 21m is the value the scenario gives for that case.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudging the start earlier
Given the receipt of a sleep started now
When the parent taps −15m and then −5m
Then the receipt's time reads 20 minutes ago, followed by "was" and the time now
And the Lamp reads "Asleep" since 20 minutes ago, for how long in clock minutes from that start to the time now ("20m" right then, "21m" once the minute turns)
```

**Test data**

- a sleep started at 9:14 AM with Start sleep, moved to 8:54 AM by the nudges and still running

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 195,592<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 195,592">

4. 👁 watched, 1.1 s after click at 195,592<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 195,592">

5. 👁 watched, 1.6 s after click at 195,592<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 195,592">

6. 👁 watched, 2.1 s after click at 195,592<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 195,592">

7. 👁 watched, 2.6 s after click at 195,592<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 195,592">

8. 👁 watched, 3.1 s after click at 195,592<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 195,592">

**The screen it ended on**, after: click at 195,592

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
