# BreastFeed · logging a breast feed with its order

❌ **Does not hold.** After tapping Log feed the home screen shows, but the Lamp reads "Last fed" "2 m" at "2:05 PM", and the screen reader reads "Last feed, 2 minutes ago, at 2:05 PM". The scenario expects "Last fed" 20 minutes ago with the feed's time and "Left → Right". The time is not 20 minutes back and no side order is shown anywhere. The screen also shows a "Couldn't save · Tap to retry" line.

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

- a Feed sheet nudged back 20 minutes, Breast step with Left then Right ticked

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.7 s after click at 233,647">

3. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.2 s after click at 233,647">

4. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.7 s after click at 233,647">

5. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.2 s after click at 233,647">

6. 👁 watched, 2.7 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.7 s after click at 233,647">

7. 👁 watched, 3.2 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
