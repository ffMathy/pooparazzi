# StartSleep · nudging the start earlier

✅ **Holds.** After −15m then −5m, the receipt's time line reads "11:32 PM · was 11:52 PM": 20 minutes before the start time 11:52 PM, then "was" and that time. The Lamp reads "Asleep" with "21 m" since 11:32 PM. The clock minute has turned since the start, which the scenario allows ("21m" once the minute turns). The screen reader confirms "Asleep, 21 minutes, since 11:32 PM".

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

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,591<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,591">

**The screen it ended on**, after: click at 196,591

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
