# Feeds · logging just the time

✅ **Holds.** After one tap on Just the time, the Feed sheet closed and Home shows the Lamp reading "Last fed" over "just now", with "9:24 AM" (the time the sheet was opened at) and no type beside it. The screen reader also reads "Last feed, just now, at 9:24 AM" with no type, and Today counts 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a fresh US install with onboarding and the tour skipped, nothing logged
- one feed with no type, logged at 9:24 AM with Just the time

**Steps** (11)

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

6. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 160,641">

7. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,641">

8. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 160,641">

11. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="logging just the time: the final screen">
