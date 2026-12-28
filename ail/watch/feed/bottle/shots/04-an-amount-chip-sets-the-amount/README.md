# WatchBottle · an amount chip sets the amount

✅ **Holds.** From "No amount", tapping the 3 fl oz chip showed it chosen (selected, with a check) and the amount read "3 fl oz". One tap on + then made the amount "3.5 fl oz" (spoken "Amount, 3.5 fl oz"), and the 2, 3 and 4 fl oz chips are all shown unchosen.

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

- a freshly installed watch (New watch) with no bottle logged, Bottle opened from Feed at 7:44 PM with no amount

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,376">

5. after: scroll down at 227,300<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 227,300">

6. after: scroll down at 227,300<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,300">

7. after: click at 227,380<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,380">

**The screen it ended on**, after: click at 361,286

<img src="final.png" width="512" alt="an amount chip sets the amount: the final screen">
