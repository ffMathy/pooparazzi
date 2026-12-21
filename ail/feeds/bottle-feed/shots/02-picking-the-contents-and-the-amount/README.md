# BottleFeed · picking the contents and the amount

✅ **Holds.** Formula shows as picked, filled and with a check, and Milk does not. After the slider was moved 12 steps (10 ml each), the amount read "120 ml". It took a few drags and arrow presses to land on exactly 12 steps. With the thumb dragged to the slider's end, the amount now reads "300 ml", and dragging past the end keeps it at 300 ml.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the contents and the amount
Given a phone in the United Kingdom, and the Bottle step
When the parent picks Formula and slides the amount 12 steps
Then Formula is picked and the amount reads "120 ml"
And at the slider's end the amount reads "300 ml"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: click at 216,473<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 216,473">

8. after: drag from 21,592 to 129,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 21,592 to 129,592">

9. after: drag from 115,592 to 134,592<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 115,592 to 134,592">

10. after: click at 133,592<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 133,592">

11. after: drag from 132,592 to 305,592<br>
   <img src="step-11.png" width="512" alt="step 11: after: drag from 132,592 to 305,592">

**The screen it ended on**, after: drag from 283,592 to 315,592

<img src="final.png" width="512" alt="picking the contents and the amount: the final screen">
