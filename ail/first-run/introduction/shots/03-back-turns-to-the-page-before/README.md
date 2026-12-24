# Introduction · back turns to the page before

✅ **Holds.** From the second page, "Sleep" (Page 2 of 6), one tap on Back turned to the first page: the heading reads "Welcome to Pooparazzi" with its paragraph, the screen reader reads "Page 1 of 6", and the first dot is the wide one.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back turns to the page before
Given the introduction on its second page, "Sleep"
When the parent taps Back
Then the first page, "Welcome to Pooparazzi", shows again
```

**Test data**

- the introduction opened from Settings &gt; About &gt; Introduction, then Next tapped once to reach "Sleep"

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 159,450<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 159,450">

4. after: click at 159,312<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,312">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

**The screen it ended on**, after: click at 159,651

<img src="final.png" width="512" alt="back turns to the page before: the final screen">
