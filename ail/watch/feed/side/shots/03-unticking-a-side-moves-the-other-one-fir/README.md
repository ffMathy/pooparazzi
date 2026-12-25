# WatchSide · unticking a side moves the other one first

✅ **Holds.** After Left was unticked (with Left 1 and Right 2 ticked before), Right is ticked with the badge "1" and is spoken "Right, first · checked"; Left is "not checked"; the order line, seen once the list is scrolled clear of Save, reads "Right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side moves the other one first
Given Side with Left and then Right ticked
When the parent unticks Left
Then Right is ticked first, spoken "Right, first", and the order line behind Save reads "Right"
```

**Test data**

- a breast feed being logged at 4:40 AM (not saved), with Left ticked first and Right second, then Left unticked

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,271">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 227,276<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,276">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. after: click at 227,276<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,276">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="unticking a side moves the other one first: the final screen">
