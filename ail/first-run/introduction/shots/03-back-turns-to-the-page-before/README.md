# Introduction · back turns to the page before

✅ **Holds.** From the second page, "Sleep", tapping Back once turned to the first page: the heading reads "Welcome to Pooparazzi" with its paragraph, the first dot is the current one, and the screen reader reads "Page 1 of 6" with Back disabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back turns to the page before
Given the introduction on its second page, "Sleep"
When the parent taps Back
Then the first page, "Welcome to Pooparazzi", shows again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: scroll down at 160,500<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 160,500">

5. after: click at 150,312<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 150,312">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

**The screen it ended on**, after: click at 159,651

<img src="final.png" width="512" alt="back turns to the page before: the final screen">
