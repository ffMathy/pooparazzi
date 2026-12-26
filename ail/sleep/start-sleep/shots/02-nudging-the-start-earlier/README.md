# StartSleep · nudging the start earlier

✅ **Holds.** After tapping −15m and then −5m on a sleep started at 9:21 PM, the receipt's time line reads "9:01 PM · was 9:21 PM" (20 minutes earlier, then "was" and the original time), and the Lamp reads "Asleep", "20m", since 9:01 PM.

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

- a fresh install (US region) with onboarding skipped and the baby awake
- a sleep started at 9:21 PM, nudged to 9:01 PM with −15m and −5m

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 289,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,378">

7. after: click at 52,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,592">

**The screen it ended on**, after: click at 195,592

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
