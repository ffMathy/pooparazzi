# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food was logged, Feed was tapped again about 3.4 s of phone time after the first Feed tap, and Just the time was tapped. No notice shows: the Today row is in its place, and the screen reader list has no "Already logged at" line. Today reads "2 feeds" ("Today: 2 feeds, 0 pee, 0 poop").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install with onboarding and the welcome tour skipped, and no feeds logged
- a Food feed logged from the Feed sheet at 3:11 PM
- a Just the time feed logged from a Feed sheet opened about 3.4 s of phone time after the first Feed tap, with the clock stepped at 0.85 s per action

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: wait 0.7 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.7 s">

7. after: wait 0.7 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.7 s">

8. after: wait 0.7 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.7 s">

9. after: wait 0.7 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.7 s">

**The screen it ended on**, after: wait 0.7 s

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
