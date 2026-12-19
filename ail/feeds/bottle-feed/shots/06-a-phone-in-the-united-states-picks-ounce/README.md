# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** On a US phone in the Bottle step, the amount read "4 fl oz" with the slider at 8 steps. With the slider dragged to its end, the amount now reads "10 fl oz", and TalkBack reads "Amount · 10 fl oz".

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

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: drag from 22,591 to 130,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 22,591 to 130,591">

8. after: click at 131,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 131,591">

**The screen it ended on**, after: drag from 132,591 to 310,591

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
