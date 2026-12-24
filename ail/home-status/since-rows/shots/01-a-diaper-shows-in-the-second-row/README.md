# SinceRows · a diaper shows in the second row

✅ **Holds.** The second row, under Awake, reads "Pee" over "just now · 8:53 PM", and the screen reader list reads "Last diaper, pee, just now, at 8:53 PM" (button). 8:53 PM is the time the diaper was logged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “sleep 40m to 20m”
- a sleep from 8:13 PM to 8:33 PM, logged at install so that the Awake row shows first
- a pee diaper logged now (8:53 PM) through Home's Diaper button, with only Pee ticked

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 40m to 20m” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 40m to 20m” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 40m to 20m” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 40m to 20m” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
