# Feeds · logging food

✅ **Holds.** After tapping Food the Feed sheet closed and no receipt followed; Home shows only the Lamp and Today. The Lamp reads "Last fed" with "11:38 AM · Food". That is the stamp 11:53 AM moved back 15 minutes with −15m, as the sheet showed ("11:38 AM · was 11:53 AM"). The Lamp's count reads 16m because the clock passed one more minute while the steps ran. Today reads 1 feed (0 pee, 0 poop). The top bar's "Couldn't save · Tap to retry" comes from the test phone, not the app.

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

- a Food feed logged at 11:38 AM, backdated 15 minutes from the 11:53 AM stamp

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,322">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,371">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="logging food: the final screen">
