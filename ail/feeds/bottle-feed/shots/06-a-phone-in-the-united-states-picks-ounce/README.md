# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** On a US phone the Bottle step's slider read "4 fl oz" at 8 steps. This was seen after step 9, where the amount went from 3.5 to 4 fl oz. Now that the slider is dragged to its end, the amount reads "10 fl oz" and "5 minutes later" is disabled. Reaching 8 steps took more than one action: a drag landed on 3.5 fl oz, then a tap on the track moved it one step on.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone in the United States picks ounces
Given a phone in the United States, and the Bottle step
When the parent slides the amount 8 steps
Then the amount reads "4 fl oz", and at the slider's end "10 fl oz"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: drag from 21,592 to 129,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 21,592 to 129,592">

8. after: click at 134,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 134,592">

**The screen it ended on**, after: drag from 133,592 to 305,592

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
