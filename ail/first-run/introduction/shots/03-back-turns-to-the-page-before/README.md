# Introduction · back turns to the page before

✅ **Holds.** From the second page, "Sleep", one tap on Back turned to the first page: the heading reads "Welcome to Pooparazzi" with its paragraph, the first dot is highlighted, and the screen reader list says "Page 1 of 6" with Back disabled.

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

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

**The screen it ended on**, after: click at 159,650

<img src="final.png" width="512" alt="back turns to the page before: the final screen">
