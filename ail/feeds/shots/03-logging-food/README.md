# Feeds · logging food

✅ **Holds.** After tapping Food the sheet closed and Home showed with no receipt on any of the watched screens (0.6 s to 3.1 s) or now. The Lamp reads "Last fed", "15 m", "4:26 PM · Food" (the sheet was opened at 4:41 PM and nudged −15m), and Today counts "1 feed".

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

- a food feed at 4:26 PM, logged from the Feed sheet opened at 4:41 PM and nudged back once with −15m

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,323<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,323">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,372">

5. 👁 watched, 0.6 s after click at 160,576<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 160,576">

6. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,576">

7. 👁 watched, 1.6 s after click at 160,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 160,576">

8. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,576">

9. 👁 watched, 2.6 s after click at 160,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 160,576">

10. 👁 watched, 3.1 s after click at 160,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,576">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="logging food: the final screen">
