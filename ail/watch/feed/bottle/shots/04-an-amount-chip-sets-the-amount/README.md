# WatchBottle · an amount chip sets the amount

✅ **Holds.** From a fresh Bottle reading "No amount", one tap on the 3 fl oz chip chose it and the amount read "3 fl oz". One tap on + then made the amount "3.5 fl oz" (spoken "Amount, 3.5 fl oz"), and the 2, 3 and 4 fl oz chips all show unchosen, with no border, check or selected state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an amount chip sets the amount
Given Bottle with no amount
When the parent taps the 3 fl oz chip
Then the chip is chosen and the amount reads "3 fl oz"
And a step up makes it "3.5 fl oz", with no chip chosen
```

**Test data**

- a fresh, unsaved Bottle opened from Feed with no amount, set to 3 fl oz by the chip and then stepped up to 3.5 fl oz

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: scroll down at 227,300<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 227,300">

5. after: scroll down at 227,300<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 227,300">

6. after: click at 227,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,378">

**The screen it ended on**, after: click at 361,286

<img src="final.png" width="512" alt="an amount chip sets the amount: the final screen">
