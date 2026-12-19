# Feeds · logging food

✅ **Holds.** After tapping Food, the sheet closed and no receipt appeared. Home's Lamp reads "Last fed" over "15 m" with "9:49 PM · Food" (the screen reader reads "Last feed, food, 15 minutes ago, at 9:49 PM"). Today shows "1 feed". The "Couldn't save" mark is the phone's lack of Play services, as the harness notes, and is outside this scenario.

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

- a fresh US install with onboarding skipped, then one Food feed logged from the Feed sheet, nudged back 15 minutes (9:49 PM, was 10:04 PM)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging food: the final screen">
