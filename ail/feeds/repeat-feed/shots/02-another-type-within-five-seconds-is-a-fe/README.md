# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After logging Food and then Just the time from the Feed sheet within about four 0.85 s steps, no "Already logged at" notice shows. The Today section is in its place and reads "2 feeds"; the screen reader also reads "Today: 2 feeds".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent logs Just the time from the Feed sheet, within five seconds of the first
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install with onboarding skipped and the clock stepped at 0.85 s per step
- a Food feed, then a Just the time feed logged from the Feed sheet about 3.4 s later

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 159,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,575">

7. after: click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,552">

8. after: click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 363,712">

9. after: click at 787,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 787,712">

10. after: click at 918,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 918,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
