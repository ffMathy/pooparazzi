# StartSleep · nudging the start earlier

✅ **Holds.** After tapping −15m and then −5m, the receipt's time line reads "6:59 PM · was 7:19 PM", which is 20 minutes before the time now (7:19 PM) followed by "was" and the time now. The Lamp reads "Asleep" with "20 m" and the start time 6:59 PM, and the screen reader reads "Asleep, 20 minutes, since 6:59 PM".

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

- a sleep started at 7:19 PM from Home, then moved back to 6:59 PM with the −15m and −5m nudges

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
