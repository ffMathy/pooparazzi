# HomeStatus · a new install has nothing to show yet

✅ **Holds.** After a New: US install with the first run skipped, Home shows the top bar "Baby" with History, Statistics and Settings buttons; the Lamp reads "Last fed" over "–" and "No feeds yet"; there are no since-rows between the Lamp and Today; Today reads 0 feeds, 0 pee, 0 poop, &lt;1m sleep; Feed, Diaper and Start sleep carry no forecast line. The screen reader list confirms the same order.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install has nothing to show yet
Given a new install, its first run skipped
Then the top bar reads "Baby" with History, Statistics and Settings
And the Lamp reads "Last fed" over "–" and "No feeds yet"
And there are no since-rows
And Today reads 0 feeds, 0 pee, 0 poop and "<1m" sleep
And Feed, Diaper and Start sleep have no forecast line
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 26,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a new install has nothing to show yet: the final screen">
