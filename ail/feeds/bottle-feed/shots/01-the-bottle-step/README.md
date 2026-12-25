# BottleFeed · the Bottle step

✅ **Holds.** After tapping Bottle on a UK phone, the sheet's title reads "Bottle" over "19:11" and the nudges −15m, −10m, −5m and +5m are still shown. "Contents · Optional" is over Milk and Formula, both only outlined with no fill or check, so neither is picked. "Amount · Optional" is over the amount slider, which reads "No amount" with its thumb at the start, and Log feed is below it.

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

- a freshly installed UK phone with no feeds logged, onboarding skipped
- the Feed sheet opened at 19:11

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 86,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 86,553">

**The screen it ended on**, after: click at 160,503

<img src="final.png" width="512" alt="the Bottle step: the final screen">
