# WatchSettings · a phone with its watch

✅ **Holds.** In Settings on the new install, the Watch section reads "Synced with watch · 4:37 PM" with a "Sync now" button under it, and "No watch yet" is not shown in the section.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone with its watch
Given a new install, its first run skipped, on a phone with its watch
When the parent opens Settings
Then once the watch has answered, Watch reads "Synced with watch ·" and a time, with "Sync now" and no "No watch yet"
```

**Test data**

- a new install (New: US) on a phone with its watch paired and in reach, the first run and the welcome tour skipped

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 289,27">

10. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 289,27">

11. 👁 watched, scroll down at 160,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 160,500">

12. after: click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 289,27">

13. after: scroll up at 160,400<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 160,400">

**The screen it ended on**, after: scroll up at 160,400

<img src="final.png" width="512" alt="a phone with its watch: the final screen">
