# StartSleep · nudging the start earlier

✅ **Holds.** After tapping −15m then −5m on a fresh receipt (started 2:08 AM), the receipt's time line reads "1:48 AM · was 2:08 AM": 20 minutes earlier, then "was" and the start time. The Lamp reads "Asleep" with "21 m" and "1:48 AM" under it. The screen reader says "Asleep, 21 minutes, since 1:48 AM". So the start is 20 minutes back. 21m is the clock-minute count once the minute has turned past 2:08, which the scenario allows ("21m" once the minute turns).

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

- a sleep started at 2:08 AM, then nudged −15m and −5m to 1:48 AM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 263,539<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 263,539">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: click at 52,591<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,591">

5. after: click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 263,539">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: click at 52,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,591">

**The screen it ended on**, after: click at 196,591

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
