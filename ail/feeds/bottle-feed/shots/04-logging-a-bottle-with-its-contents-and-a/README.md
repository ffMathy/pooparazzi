# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After one tap on Log feed the sheet closed and no receipt appeared in the 8 watched screens. The Lamp read "Last fed" over "just now" with "01:58 · Bottle", and was spoken "Last feed, bottle, formula, just now, at 01:58". History now lists "Bottle · Formula" over "01:58 · 120 ml".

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

- a fresh UK phone with onboarding skipped and no earlier feeds
- one bottle feed logged at 01:58 with Formula and 120 ml

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,503<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,503">

7. after: click at 216,473<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 216,473">

8. after: click at 131,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 131,592">

9. 👁 watched, 0.6 s after click at 233,648<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 233,648">

10. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,648">

11. 👁 watched, 1.6 s after click at 233,648<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 233,648">

12. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 233,648">

13. 👁 watched, 2.6 s after click at 233,648<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 233,648">

14. 👁 watched, 3.1 s after click at 233,648<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 233,648">

15. 👁 watched, 3.6 s after click at 233,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.6 s after click at 233,648">

16. 👁 watched, click at 204,26<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 204,26">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
