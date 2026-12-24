# WatchBottle · the bottle screen

✅ **Holds.** After tapping Bottle on Feed type, the title read "Bottle · 6:07 PM", the time of the Feed tap, over Milk and Formula, neither chosen. The amount reads "No amount"; "0.5 fl oz less" is listed as disabled and tapping it changed nothing. The chips read 2, 3 and 4 fl oz, none chosen.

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

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, scroll down at 227,300<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, scroll down at 227,300">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. after: scroll down at 227,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,300">

**The screen it ended on**, after: click at 93,322

<img src="final.png" width="512" alt="the bottle screen: the final screen">
