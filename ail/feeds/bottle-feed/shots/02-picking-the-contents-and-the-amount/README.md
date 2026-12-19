# BottleFeed · picking the contents and the amount

✅ **Holds.** On the UK phone's Bottle step, Formula shows its check and is the selected radio button. After the slide the amount read "120 ml"; dragged to the slider's end it now reads "300 ml".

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

- the Feed sheet's Bottle step on a newly installed UK phone, with Formula picked

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 215,473<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 215,473">

3. after: drag from 21,591 to 129,591<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 21,591 to 129,591">

4. after: drag from 115,591 to 134,591<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 115,591 to 134,591">

5. after: click at 134,591<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 134,591">

**The screen it ended on**, after: drag from 132,591 to 310,591

<img src="final.png" width="512" alt="picking the contents and the amount: the final screen">
