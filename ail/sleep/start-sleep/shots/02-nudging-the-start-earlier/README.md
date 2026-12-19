# StartSleep · nudging the start earlier

✅ **Holds.** After −15m and −5m on a sleep started at 9:49 PM, the receipt's time line reads "9:29 PM · was 9:49 PM", which is 20 minutes earlier followed by "was" and the time now. The Lamp reads "Asleep" with "20m" since 9:29 PM, and the screen reader says "Asleep, 20 minutes, since 9:29 PM". The clock is still 9:49 PM, so the minute hasn't turned and "20m" is the expected reading.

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

- a sleep started at 9:49 PM, then nudged −15m and −5m to 9:29 PM (an earlier backdated sleep was undone first)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 918,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 918,712">

4. after: click at 918,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 918,712">

5. after: click at 918,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 918,712">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 918,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 918,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
