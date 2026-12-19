# BreastFeed · logging a breast feed with its order

❌ **Does not hold.** After tapping Log feed the sheet closed, but the Lamp reads "Last fed" "2 m" at "10:59 AM" with no side order (TalkBack: "Last feed, 2 minutes ago, at 10:59 AM"), and the banner still reads "Couldn't save · Tap to retry". The spec says the Lamp reads "Last fed" 20 minutes ago with the feed's time (10:40 AM) and "Left → Right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- a Breast feed on a sheet nudged back 20 minutes (10:40, was 11:00), with Left ticked first and Right second

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 233,647">

3. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 233,647">

4. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 233,647">

5. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 233,647">

6. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 233,647">

7. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
