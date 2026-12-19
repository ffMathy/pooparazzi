# WatchSettings · a phone that can't reach the watch service

✅ **Holds.** In Settings, the Watch group reads "Couldn't save · Tap to retry" in the error colour, with the warning icon and an outlined "Sync now" pill under it. "No watch yet" appears nowhere: not on screen, and not in the screen reader's list either. This is on a new install (New: US) with its first run skipped, on the test phone whose watch service fails.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone that can't reach the watch service
Given a new install, its first run skipped, on a phone whose watch service fails
When the parent opens Settings
Then once it has tried, Watch reads "Couldn't save · Tap to retry" (while trying, "Syncing with watch…"), with "Sync now" and no "No watch yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 371,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 371,712">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. 👁 watched, 0.9 s after click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 289,26">

5. 👁 watched, 1.7 s after click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.7 s after click at 289,26">

6. 👁 watched, 2.5 s after click at 289,26<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.5 s after click at 289,26">

7. 👁 watched, 3.3 s after click at 289,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.3 s after click at 289,26">

8. 👁 watched, scroll down at 160,400<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 160,400">

**The screen it ended on**, after: click at 289,26

<img src="final.png" width="512" alt="a phone that can't reach the watch service: the final screen">
