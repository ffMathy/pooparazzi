# WatchSettings · a phone with its watch

✅ **Holds.** In Settings, opened on a new install with its first run skipped and the watch joined, the Watch section reads "Synced with watch · 1:07 AM" with a "Sync now" button under it. "No watch yet" is not shown anywhere in the section, which goes straight on to "On the watch face".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone with its watch
Given a new install, its first run skipped, on a phone with its watch
When the parent opens Settings
Then once the watch has answered, Watch reads "Synced with watch ·" and a time, with "Sync now" and no "No watch yet"
```

**Test data**

- a new install (New: US) on a phone joined to its watch, with the first run skipped (Skip for now, then Skip on the intro)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: wait 2 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 2 s">

8. after: scroll down at 159,500<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 159,500">

9. after: scroll up at 159,400<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll up at 159,400">

**The screen it ended on**, after: scroll up at 159,400

<img src="final.png" width="512" alt="a phone with its watch: the final screen">
