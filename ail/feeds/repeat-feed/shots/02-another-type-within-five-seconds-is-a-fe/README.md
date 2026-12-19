# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After logging Food and then, about 2 s later, Just the time from the Feed sheet, no notice shows. Today reads "2 feeds, 0 pee, 0 poop" in its usual place, and Last fed reads "just now" at 1:34 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent logs Just the time from the Feed sheet, within five seconds of the first
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- on a freshly installed US app: a Food feed, then a Just the time feed logged about 2 s later, both at 1:34 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,575">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
