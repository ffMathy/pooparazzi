# StartSleep · nudging the start earlier

✅ **Holds.** After tapping −15m then −5m, the receipt's time line reads "7:31 PM · was 7:51 PM", 20 minutes before the logged start and followed by "was" and that time. The Lamp reads "Asleep" over "21 m" with "7:31 PM" under it: the 20 minutes plus the minute that has since turned. The screen reader confirms this as "Asleep, 21 minutes, since 7:31 PM".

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

- a sleep started at 7:51 PM, then moved back to 7:31 PM by the −15m and −5m nudges

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,591<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,591">

**The screen it ended on**, after: click at 196,591

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
