# Feeds · logging food

✅ **Holds.** After tapping Food on the sheet at 1:34 AM · was 1:49 AM, the sheet closed and no receipt appeared in any of the watched screens or now. The Lamp reads "Last fed", "15 m", "1:34 AM · Food", and Today counts "1 feed".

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

- a food feed logged at 1:34 AM, from a Feed sheet opened at 1:49 AM and nudged back 15 minutes, with no feeds logged before it

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 85,552<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,552">

4. after: click at 52,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,372">

5. 👁 watched, 0.6 s after click at 100,576<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 100,576">

6. 👁 watched, 1.1 s after click at 100,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 100,576">

7. 👁 watched, 1.6 s after click at 100,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 100,576">

8. 👁 watched, 2.1 s after click at 100,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 100,576">

9. 👁 watched, 2.6 s after click at 100,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 100,576">

10. 👁 watched, 3.1 s after click at 100,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 100,576">

**The screen it ended on**, after: click at 100,576

<img src="final.png" width="512" alt="logging food: the final screen">
