# Feeds · logging food

✅ **Holds.** After tapping Food once, the Feed sheet closed and Home showed with no receipt on any of the six screens watched over about 3 s, nor now. The Lamp reads "Last fed" 15 m with "2:53 PM · Food" (screen reader: "Last feed, food, 15 minutes ago, at 2:53 PM"), matching the sheet's nudged time (2:53 PM · was 3:08 PM). Today shows 1 feed.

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

- a fresh US install with onboarding skipped and nothing logged
- a food feed at 2:53 PM, logged from the Feed sheet opened at 3:08 PM and nudged back once with −15m

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,372<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,372">

7. 👁 watched, 0.6 s after click at 98,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 98,576">

8. 👁 watched, 1.1 s after click at 98,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 98,576">

9. 👁 watched, 1.6 s after click at 98,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 98,576">

10. 👁 watched, 2.1 s after click at 98,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 98,576">

11. 👁 watched, 2.6 s after click at 98,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 98,576">

12. 👁 watched, 3.1 s after click at 98,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 98,576">

**The screen it ended on**, after: click at 98,576

<img src="final.png" width="512" alt="logging food: the final screen">
