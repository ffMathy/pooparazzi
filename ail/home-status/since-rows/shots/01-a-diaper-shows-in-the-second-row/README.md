# SinceRows · a diaper shows in the second row

✅ **Holds.** Home's diaper row (row 2; no sleep has ended, so there is no row 1) reads "Pee" over "just now · 5:48 AM", matching the logged time of 05:48. TalkBack reads it as "Last diaper, pee, just now, at 5:48 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “pee now”
- a fresh US install with one pee diaper logged now (Sun 20 Dec 05:48)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee now” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee now” at 640,519<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee now” at 640,519">

**The screen it ended on**, after: click at 363,711

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
