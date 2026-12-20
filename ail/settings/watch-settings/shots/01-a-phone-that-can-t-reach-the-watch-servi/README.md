# WatchSettings · a phone that can't reach the watch service

✅ **Holds.** After Settings opened, Watch first showed "Syncing with watch…" and now reads "Couldn't save · Tap to retry" (in red with the watch icon), with a "Sync now" pill under it. There is no "No watch yet" anywhere in Settings; the screen reader list shows Watch, Couldn't save · Tap to retry, Sync now · button.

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

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 365,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 365,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 3 s">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a phone that can't reach the watch service: the final screen">
