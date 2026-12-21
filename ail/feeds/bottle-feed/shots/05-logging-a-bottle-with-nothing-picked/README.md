# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After tapping Log feed with nothing picked, the Lamp reads "Last fed" over "just now" with "06:03 · Bottle". The screen reader speaks it as "Last feed, bottle, just now, at 06:03 · button", with no Milk or Formula. The "Couldn't save" line is the phone's missing Play services, as the harness notes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,503<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,503">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
