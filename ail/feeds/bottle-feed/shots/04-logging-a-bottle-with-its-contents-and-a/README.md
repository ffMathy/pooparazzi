# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After Log feed was tapped once, the sheet closed and no receipt appeared in the 8 watched screens. The Lamp read "Last fed" over "1 m" with "07:11 · Bottle", and its spoken line included "bottle, formula". History now lists "Bottle · Formula" over "07:11 · 120 ml".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with its contents and amount
Given a phone in the United Kingdom, and the Bottle step with Formula and 120 ml
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Bottle", spoken with "bottle, formula"
And History lists it as "Bottle · Formula" over the feed's time and "120 ml"
```

**Test data**

- a new UK phone with no feeds logged before
- one bottle feed at 07:11 with Formula and 120 ml, logged through the Bottle step

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 216,473<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 216,473">

3. after: click at 131,592<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 131,592">

4. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 233,647">

5. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 233,647">

6. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 233,647">

7. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 233,647">

8. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 233,647">

9. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 233,647">

10. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 233,647">

11. 👁 watched, click at 204,26<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 204,26">

12. after: click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
