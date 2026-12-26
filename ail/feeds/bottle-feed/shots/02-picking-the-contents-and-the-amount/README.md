# BottleFeed · picking the contents and the amount

✅ **Holds.** On the UK phone's Bottle step, Formula is picked (filled, with a check) and Milk is not. With the slider at 12 steps the amount read "120 ml" (seen on the earlier screen after the tap at 12 steps), and now, with the slider at its end, it reads "300 ml".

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

- a new UK phone with no feeds, the Feed sheet on its Bottle step at 21:38, Formula picked, the amount set to 120 ml and then to 300 ml (not logged)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 216,473<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 216,473">

3. after: drag from 22,592 to 130,592<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 22,592 to 130,592">

4. after: drag from 115,592 to 134,592<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 115,592 to 134,592">

5. after: click at 133,592<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 133,592">

6. after: drag from 133,592 to 300,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 133,592 to 300,592">

**The screen it ended on**, after: drag from 282,592 to 316,592

<img src="final.png" width="512" alt="picking the contents and the amount: the final screen">
