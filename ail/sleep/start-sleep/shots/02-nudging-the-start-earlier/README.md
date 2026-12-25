# StartSleep · nudging the start earlier

✅ **Holds.** After tapping −15m and then −5m on the receipt of a sleep started at 1:42 AM, the receipt's time line reads "1:22 AM · was 1:42 AM", 20 minutes earlier followed by "was" and the time it was started. The Lamp reads "Asleep", "21m", since 1:22 AM, which is right in clock minutes because the minute had turned to 1:43 AM.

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

- a fresh US install with the baby awake and no logs
- a sleep started at 1:42 AM with Start sleep, nudged to 1:22 AM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,378">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 0.6 s after click at 195,592<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 195,592">

9. 👁 watched, 1.1 s after click at 195,592<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 195,592">

10. 👁 watched, 1.6 s after click at 195,592<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 195,592">

11. 👁 watched, 2.1 s after click at 195,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 195,592">

**The screen it ended on**, after: click at 195,592

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
