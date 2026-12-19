# Feeds · logging food

✅ **Holds.** After tapping Food the Feed sheet closed and no receipt appeared. The Lamp reads "Last fed" over "15 m" with "7:12 PM · Food", and TalkBack reads "Last feed, food, 15 minutes ago, at 7:12 PM". Today shows "1 feed". The top bar's "Couldn't save · Tap to retry" belongs to the test phone, as the panel notes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food
Given the Feed sheet opened now, nudged back 15 minutes with −15m
When the parent taps Food
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 15 minutes ago, with the feed's time and "Food"
And Today counts 1 feed
```

**Test data**

- a food feed logged from the Feed sheet, nudged back 15 minutes with −15m to 7:12 PM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,322">

3. after: click at 85,552<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,552">

4. after: click at 52,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,371">

5. after: click at 98,575<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 98,575">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging food: the final screen">
