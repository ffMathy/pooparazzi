# BottleFeed · the Bottle step

✅ **Holds.** After tapping Bottle, the sheet's title reads "Bottle" over "05:58", and the nudges −15m, −10m, −5m and +5m (disabled) are still there. Below them "Contents · Optional" sits over Milk and Formula; both are outlined, neither picked, and TalkBack reads them as plain radiobuttons with no 'checked'. Then "Amount · Optional" sits over the amount, which reads "No amount", over a full-width slider, with the "Log feed" button at the end.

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

- possibly a stray feed at 05:58, logged by one of the repeated Feed taps: the Lamp behind the sheet reads 'just now · 05:58 · Food'

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

**The screen it ended on**, after: click at 159,502

<img src="final.png" width="512" alt="the Bottle step: the final screen">
