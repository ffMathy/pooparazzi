# StartSleep · nudging the start earlier

✅ **Holds.** After −15m then −5m the receipt's time line reads "11:26 AM · was 11:46 AM" (20 minutes before the logged 11:46 AM, then "was" and that time). The Lamp reads "Asleep" with "21 m" and "11:26 AM" as its start; the screen reader reads it as "Asleep, 21 minutes, since 11:26 AM". 21m is the clock-minute count once the minute has turned past 11:46, which the scenario allows.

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

- a sleep started at 11:46 AM, nudged back to 11:26 AM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,592<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,592">

**The screen it ended on**, after: click at 195,592

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
