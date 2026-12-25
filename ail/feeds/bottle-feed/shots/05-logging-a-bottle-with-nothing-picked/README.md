# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After tapping Log feed with nothing picked, the sheet closed and the Lamp reads "Last fed" over "1 m" with "13:19 · Bottle", the time the feed was stamped. The screen reader speaks "Last feed, bottle, 1 minute ago, at 13:19", with neither milk nor formula mentioned.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- a fresh install on a phone in the United Kingdom, onboarding skipped, with no earlier feeds
- one bottle feed logged at 13:19 with no contents and no amount

**Steps** (6)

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

6. after: click at 160,503<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,503">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
