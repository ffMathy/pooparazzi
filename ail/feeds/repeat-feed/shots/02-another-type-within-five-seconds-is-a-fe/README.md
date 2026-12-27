# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food was logged and Feed was tapped again within five seconds (step clock, about 3-4 steps of 0.85 s after the first Feed tap), tapping Just the time closed the sheet. Today reads "2 feeds", with Last fed "just now" at 5:12 PM. No "Already logged at" notice shows in place of Today, on the screen now or on any of the 6 watched screens.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install with first run skipped and no earlier logs
- a Food feed logged from the Feed sheet at 5:12 PM
- a feed with just the time, logged from the Feed sheet at 5:12 PM, within five seconds of the first

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 680,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 680,712">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 160,641">

11. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,641">

12. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 160,641">

13. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,641">

14. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 160,641">

15. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
