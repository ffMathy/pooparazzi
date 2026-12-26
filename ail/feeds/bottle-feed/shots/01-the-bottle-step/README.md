# BottleFeed · the Bottle step

✅ **Holds.** After tapping Bottle in the Feed sheet (UK phone, opened at 10:54), the sheet's title reads "Bottle" over "10:54" and the nudges −15m, −10m, −5m, +5m are still there. "Contents · Optional" is over Milk and Formula, both outlined with no fill or check, so neither is picked. "Amount · Optional" is over the slider, which reads "No amount" with its thumb at the start, and Log feed follows below.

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

- a fresh install on a phone in the United Kingdom, onboarding skipped, no feeds logged
- the Feed sheet opened at 10:54

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 160,503<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 160,503">

8. 👁 watched, 1.1 s after click at 160,503<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,503">

9. 👁 watched, 1.6 s after click at 160,503<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 160,503">

10. 👁 watched, 2.1 s after click at 160,503<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,503">

**The screen it ended on**, after: click at 160,503

<img src="final.png" width="512" alt="the Bottle step: the final screen">
