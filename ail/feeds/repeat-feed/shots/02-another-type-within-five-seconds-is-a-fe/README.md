# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After logging Food and then, within about two clock steps (~1.7 s), Just the time from the Feed sheet, the home screen shows Today with "2 feeds". No "Already logged at" notice appeared on any of the watched screens or the screen now. The "Couldn't save" badge is the emulator's missing Play services, as the harness notes, not the repeat notice.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent logs Just the time from the Feed sheet, within five seconds of the first
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install (onboarding skipped) with Food logged, then Just the time logged from the Feed sheet seconds later

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 160,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,575">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 160,641">

9. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,641">

10. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 160,641">

11. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,641">

12. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
