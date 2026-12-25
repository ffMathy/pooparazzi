# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** From Feed type, opened just before by tapping the Feed row, a swipe right brought Main back: it shows the time, the Feed row, the Diaper row and Start sleep. The Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged. The swipe was made with the simulator's Back control, which its help text defines as "a swipe right"; a mouse drag across the watch from 60,320 to 420,320 had not been taken as a swipe and left Feed type open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from feed type logs nothing
Given Feed type, opened just now
When the parent swipes right
Then Main is back, and the Feed row still reads "No feeds yet"
```

**Test data**

- a new watch with no feeds or diapers logged (New watch)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: drag from 60,320 to 420,320<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 60,320 to 420,320">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
