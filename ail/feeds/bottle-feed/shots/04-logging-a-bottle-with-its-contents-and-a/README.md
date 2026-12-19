# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After Log feed the sheet closed and no receipt appeared. The Lamp read "Last fed" over the minutes since the feed, with "14:25 · Bottle", and was spoken with "bottle, formula". History now lists "Bottle · Formula" over "14:25 · 120 ml", which the screen reader reads as "Bottle, Formula, 14:25, 120 ml".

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

- on a new UK phone, a bottle feed logged at 14:25 with Formula and 120 ml

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 159,502<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,502">

8. after: click at 215,473<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 215,473">

9. after: drag from 22,591 to 130,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 22,591 to 130,591">

10. after: drag from 115,591 to 134,591<br>
   <img src="step-10.png" width="512" alt="step 10: after: drag from 115,591 to 134,591">

11. after: click at 136,591<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 136,591">

12. after: click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 234,647">

13. 👁 watched, 0.6 s after click at 204,26<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 204,26">

14. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 204,26">

15. 👁 watched, 1.6 s after click at 204,26<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 204,26">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
