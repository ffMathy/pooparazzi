# BottleFeed · logging a bottle with its contents and amount

✅ **Holds.** After Log feed the sheet closed and no receipt followed. The Lamp read "Last fed" with the minutes since the feed, and "18:37 · Bottle", spoken with "bottle, formula". History now lists "Bottle · Formula" over "18:37 · 120 ml" under Today.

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

- a fresh UK install, onboarding skipped, with one bottle feed of Formula, 120 ml, logged at 18:37 today

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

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

9. after: click at 134,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 134,591">

10. after: click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,647">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
