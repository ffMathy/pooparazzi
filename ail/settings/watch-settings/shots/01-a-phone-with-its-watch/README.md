# WatchSettings · a phone with its watch

✅ **Holds.** On a new install with the first run skipped and the watch joined, Settings' Watch section reads "Synced with watch · 8:41 PM" with a "Sync now" button, and no "No watch yet" is shown in the section.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone with its watch
Given a new install, its first run skipped, on a phone with its watch
When the parent opens Settings
Then once the watch has answered, Watch reads "Synced with watch ·" and a time, with "Sync now" and no "No watch yet"
```

**Test data**

- a new US install with its first run skipped, on a phone with its watch already joined

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

6. after: scroll down at 160,550<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,550">

7. after: scroll up at 160,400<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll up at 160,400">

**The screen it ended on**, after: scroll up at 160,400

<img src="final.png" width="512" alt="a phone with its watch: the final screen">
