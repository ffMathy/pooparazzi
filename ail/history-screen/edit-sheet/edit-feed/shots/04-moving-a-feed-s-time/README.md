# EditFeed · moving a feed's time

✅ **Holds.** After tapping +5m the Time showed "11:05 AM, was 11:00 AM". After Save, yesterday (Fri 18 Dec) lists one row, "Bottle" at 11:05 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps +5m under Time
Then Time reads 11:05 AM and "was 11:00 AM", and Save lists "Bottle" at 11:05 AM
```

**Test data**

- a feed yesterday at 11:00 AM, set to Bottle through its edit sheet

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,297<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,297">

3. after: click at 159,158<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,158">

4. after: click at 233,614<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,614">

5. after: click at 160,297<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,297">

6. after: click at 266,314<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 266,314">

**The screen it ended on**, after: click at 233,614

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
