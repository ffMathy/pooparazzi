# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** After Feed type was opened from Main and swiped right (through the harness's Back, which it defines as "a swipe right"; a mouse drag across the watch had no effect), Main is back with its Feed, Diaper and Start sleep controls, and the Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from feed type logs nothing
Given Feed type, opened just now
When the parent swipes right
Then Main is back, and the Feed row still reads "No feeds yet"
```

**Test data**

- a newly installed watch (New watch) with no feeds or diapers logged

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: drag from 60,320 to 420,320<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 60,320 to 420,320">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
