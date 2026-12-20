# SinceRows · a diaper shows in the second row

✅ **Holds.** On Home the second row reads "Pee" over "just now · 3:07 AM". The screen reader list reads it as "Last diaper, pee, just now, at 3:07 AM · button". This matches the diaper logged at 03:07.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “sleep 1h to 30m; pee now”
- typed “pee now”
- a fresh US install with one pee diaper logged now (Sun 20 Dec 03:07)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1h to 30m; pee now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1h to 30m; pee now” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee now” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee now” at 640,527">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
