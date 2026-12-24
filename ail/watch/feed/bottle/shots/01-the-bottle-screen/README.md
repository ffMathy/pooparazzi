# WatchBottle · the bottle screen

✅ **Holds.** After one tap on Bottle from Feed type, the title read "Bottle · 12:58 PM", the time of the Feed tap, over Milk and Formula, neither chosen. The amount reads "No amount", "0.5 fl oz less" is disabled while "0.5 fl oz more" is not, and the chips read 2, 3 and 4 fl oz with none chosen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the bottle screen
Given Feed type on a watch set to US English, with no bottle logged
When the parent taps Bottle
Then Bottle reads "Bottle · " and the time of the Feed tap, over Milk and Formula, neither chosen
And the amount reads "No amount", its "0.5 fl oz less" button can't be tapped, and the chips read 2, 3 and 4 fl oz, none chosen
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,376">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: scroll down at 227,330<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,330">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="the bottle screen: the final screen">
