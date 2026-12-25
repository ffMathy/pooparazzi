# WatchSide · unticking a side moves the other one first

✅ **Holds.** After unticking Left, Left is an empty checkbox and Right is ticked with the badge "1", spoken "Right, first · checked". The order line, which sits behind Save until the list is scrolled, reads "Right" and is spoken "Right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side moves the other one first
Given Side with Left and then Right ticked
When the parent unticks Left
Then Right is ticked first, spoken "Right, first", and the order line behind Save reads "Right"
```

**Test data**

- an unsaved breast feed opened at 9:50 AM, with Left ticked first and Right second, then Left unticked

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 227,264<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,264">

5. after: click at 227,276<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,276">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. after: click at 227,276<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,276">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="unticking a side moves the other one first: the final screen">
