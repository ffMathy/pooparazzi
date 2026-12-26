# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After Log feed was tapped on the Bottle step with nothing picked, the Lamp reads "Last fed", "just now", "16:57 · Bottle", and the screen reader speaks "Last feed, bottle, just now, at 16:57", with neither formula nor milk named.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- a bottle feed at 16:57 on the UK phone, with no contents and no amount picked
- an earlier bottle feed with formula at 16:55, left by a previous scenario

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. after: wait 6 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 6 s">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 159,503<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,503">

6. after: click at 233,648<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,648">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
