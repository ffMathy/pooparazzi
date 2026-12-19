# StartSleep · nudging the start earlier

✅ **Holds.** After −15m then −5m, the receipt's time line reads "12:52 PM · was 1:12 PM": 20 minutes before the time it was started, then "was" and the time now. The Lamp reads "Asleep" over "20 m" with 12:52 PM, and the screen reader says "Asleep, 20 minutes, since 12:52 PM".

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

- a sleep started at 1:12 PM (the time now), nudged back to 12:52 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,539<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,539">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

**The screen it ended on**, after: click at 195,591

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
