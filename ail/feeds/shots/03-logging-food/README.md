# Feeds · logging food

❌ **Does not hold.** After tapping Food the sheet closed with no receipt, and the Lamp reads "Last fed" 15m with "11:45 PM · Food". But Today still reads "0 feeds" (spoken "Today: 0 feeds, 0 pee, 0 poop") even after waiting; the scenario says Today counts 1 feed. Home also shows "Couldn't save · Tap to retry".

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

- a food feed logged from the Feed sheet, nudged back 15 minutes to 11:45 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 159,575<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,575">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging food: the final screen">
