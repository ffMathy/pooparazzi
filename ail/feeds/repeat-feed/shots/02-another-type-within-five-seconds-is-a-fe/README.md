# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After logging Food from the Feed sheet and then Just the time from the Feed sheet within a few stepped seconds (stepped clock), no "Already logged at" notice shows: the Today card is in its place and reads "2 feeds". The screen reader list also reads "Today: 2 feeds".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent logs Just the time from the Feed sheet, within five seconds of the first
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install with onboarding skipped, a Food feed at 12:13 AM and then a Just the time feed seconds later

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 787,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 787,712">

6. after: click at 918,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 918,712">

7. after: click at 918,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 918,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
