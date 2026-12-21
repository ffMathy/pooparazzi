# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After tapping Log feed the sheet closed with no receipt. The "Couldn't save" note comes from the harness, which has no Play services. The Lamp read "Last fed" over the minutes since the feed (1 m, as the clock had moved on) with "14:11 · Bottle", spoken "Last feed, bottle, formula, 1 minute ago, at 14:11". History now lists "Bottle · Formula" over "14:11 · 120 ml".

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

- a fresh UK install with one bottle feed logged at 14:11: Formula, 120 ml

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: click at 216,473<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 216,473">

8. after: drag from 21,591 to 129,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 21,591 to 129,591">

9. after: drag from 115,591 to 134,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 115,591 to 134,591">

10. after: click at 134,591<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 134,591">

11. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 233,647">

12. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 233,647">

13. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 233,647">

14. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 233,647">

15. 👁 watched, 2.7 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.7 s after click at 233,647">

16. 👁 watched, click at 204,26<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 204,26">

17. after: click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
