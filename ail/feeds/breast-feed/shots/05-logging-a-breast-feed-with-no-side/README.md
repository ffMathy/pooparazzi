# BreastFeed · logging a breast feed with no side

✅ **Holds.** After tapping Log feed with nothing ticked, the Lamp reads "Last fed" over "just now" with "9:28 AM · Breast"; when the clock minute turned it changed to "1 m", still with "9:28 AM · Breast" (screen reader: "Last feed, breast, 1 minute ago, at 9:28 AM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a new US install with no feeds, onboarding and tour skipped
- one breast feed at 9:28 AM logged with no side ticked

**Steps** (9)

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

6. after: click at 160,431<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,431">

7. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 234,647">

8. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 234,647">

9. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
