# Feeds · logging food

✅ **Holds.** After tapping Food the Feed sheet closed (gone by 1.2 s) and no receipt followed. The Lamp reads "Last fed" over "15 m" with "7:44 PM · Food" (spoken "Last feed, food, 15 minutes ago, at 7:44 PM"), and Today shows 1 feed.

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

- a fresh US install (New: US), with one food feed logged from the Feed sheet nudged back 15 minutes to 7:44 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. 👁 watched, 0.7 s after click at 160,575<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 160,575">

8. 👁 watched, 1.2 s after click at 160,575<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 160,575">

9. 👁 watched, 1.7 s after click at 160,575<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after click at 160,575">

10. 👁 watched, 2.2 s after click at 160,575<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 160,575">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="logging food: the final screen">
