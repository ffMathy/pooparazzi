# WatchSide · unticking a side moves the other one first

✅ **Holds.** After unticking Left, Left's box is empty and Right is ticked with the place badge "1"; the screen reader panel lists "Right, first · checked · checkbox"; and the order line under Right, seen once the list is scrolled, reads "Right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side moves the other one first
Given Side with Left and then Right ticked
When the parent unticks Left
Then Right is ticked first, spoken "Right, first", and the order line behind Save reads "Right"
```

**Test data**

- a breast feed being logged at 7:54 PM (not saved), with Left ticked first and Right second, then Left unticked

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 227,264<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,264">

4. after: click at 227,276<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,276">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

6. after: click at 227,276<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,276">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="unticking a side moves the other one first: the final screen">
