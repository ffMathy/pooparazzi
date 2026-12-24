# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food was logged, Feed was tapped again about 3.4-4.25 s after the first tap on Feed (stepped clock, 0.85 s a step) and Just the time was tapped. Today now reads "2 feeds" and is shown in its usual place, with no "Already logged at" notice on the screen or in the screen reader's list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh install (New: US) with onboarding skipped, 0 feeds
- a Food feed logged from the Feed sheet at 5:23 AM
- a Just the time feed logged from the Feed sheet at 5:23 AM, its sheet opened within 5 s of the first

**Steps** (8)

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

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
