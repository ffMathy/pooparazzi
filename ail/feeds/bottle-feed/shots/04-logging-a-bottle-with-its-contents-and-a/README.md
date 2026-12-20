# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After Log feed the sheet closed with no receipt. The Lamp now reads "Last fed" over "2 m" with "02:24 · Bottle", and the screen reader speaks it as "Last feed, bottle, formula, 2 minutes ago, at 02:24". History listed the feed as "Bottle · Formula" over "02:24 · 120 ml". The "Couldn't save" chip is the phone having no Play services, which the app's notes explain.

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

- on a fresh UK install, a bottle feed of Formula, 120 ml, logged at 02:24

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

7. after: click at 215,473<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 215,473">

8. after: drag from 21,591 to 129,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 21,591 to 129,591">

9. after: click at 133,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 133,591">

10. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 233,647">

11. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,647">

12. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 233,647">

13. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 233,647">

14. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 233,647">

15. 👁 watched, click at 204,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 204,27">

16. after: click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,647">

17. after: wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1 s">

18. after: click at 26,26<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
