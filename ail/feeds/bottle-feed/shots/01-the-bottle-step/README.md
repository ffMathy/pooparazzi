# BottleFeed · the Bottle step

✅ **Holds.** After tapping Bottle, the sheet's title reads "Bottle" over "10:08" and the nudges -15m, -10m, -5m and +5m (dimmed) are still there. "Contents · Optional" stands over Milk and Formula, both only outlined with no fill or check, so neither is picked. "Amount · Optional" stands over "No amount" and the slider with its thumb at the start, then the Log feed button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Bottle step
Given a phone in the United Kingdom, and the Feed sheet opened now
When the parent taps Bottle
Then the sheet's title reads "Bottle" over the time, and the nudges stay
And it reads "Contents · Optional" over Milk and Formula, neither picked
And "Amount · Optional" over the amount slider, which reads "No amount", then Log feed
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 411,712">

3. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 411,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 85,553">

9. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 85,553">

10. 👁 watched, click at 159,503<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,503">

11. 👁 watched, 1.1 s after click at 159,503<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,503">

12. 👁 watched, 2.1 s after click at 159,503<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,503">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="the Bottle step: the final screen">
