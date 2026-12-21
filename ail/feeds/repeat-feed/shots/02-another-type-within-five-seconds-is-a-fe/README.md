# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food then Feed → Just the time within a few steps, the Today card is in its usual place, with no "Already logged at" notice. It reads "2 feeds, 0 pee, 0 poop, &lt;1m sleep", and Last fed says "just now" at 9:09 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a Food feed logged from the Feed sheet, then a Just-the-time feed logged about 3 clock steps later, on a freshly installed US app

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 787,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 787,712">

6. after: click at 917,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 917,712">

7. after: click at 917,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 917,712">

8. after: click at 917,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 917,712">

**The screen it ended on**, after: click at 917,712

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
