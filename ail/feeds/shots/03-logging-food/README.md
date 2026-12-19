# Feeds · logging food

✅ **Holds.** After tapping Food the sheet closed and no receipt appeared; Home is shown directly. The Lamp reads "Last fed" over "16 m" and the line "1:05 PM · Food". 1:05 PM is the feed's time: the Feed stamp was 1:20 PM, backdated 15 minutes. The Lamp shows 16 rather than 15 only because the real-time clock moved past the next minute during the steps. Today reads "1 feed".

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

- one Food feed logged from the Feed sheet, backdated with −15m to 1:05 PM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging food: the final screen">
