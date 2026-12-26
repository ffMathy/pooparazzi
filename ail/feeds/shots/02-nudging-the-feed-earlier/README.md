# Feeds · nudging the feed earlier

✅ **Holds.** On a Feed sheet opened at 9:29 PM with +5m dimmed, tapping −15m and then −5m made the time line read "9:09 PM · was 9:29 PM": 20 minutes earlier, followed by "was" and the time it was opened. +5m is now as bright as the other nudges, and the screen reader lists it as "5 minutes later · button", not disabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudging the feed earlier
Given the Feed sheet opened now
When the parent taps −15m and then −5m
Then the time reads 20 minutes ago, followed by "was" and the time now
And +5m can be tapped again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,414<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,414">

5. after: click at 265,417<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 265,417">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 52,372<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,372">

8. after: click at 195,372<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,372">

**The screen it ended on**, after: scroll down at 600,130

<img src="final.png" width="512" alt="nudging the feed earlier: the final screen">
