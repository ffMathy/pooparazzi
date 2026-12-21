# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** This is the Bottle step on a New: US phone. With the slider moved 8 steps (½ fl oz each) the amount read "4 fl oz". With the slider at its end the amount reads "10 fl oz", as the scenario says.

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

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: drag from 21,591 to 129,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 21,591 to 129,591">

8. after: click at 137,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 137,591">

9. after: drag from 133,591 to 298,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 133,591 to 298,591">

**The screen it ended on**, after: click at 291,591

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
