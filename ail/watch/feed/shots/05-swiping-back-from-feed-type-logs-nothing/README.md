# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** From a freshly opened Feed type, Back (which the app's legend defines as "a swipe right") returned to Main, and the Feed row still reads "No feeds yet" (screen reader: "Feed. No feeds yet"). Caveat: the swipe was performed with the Back control, not a real finger swipe; an earlier mouse drag from 60,345 to 400,345 on Feed type acted as a tap and opened Bottle instead of going back.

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

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: drag from 60,345 to 400,345<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 60,345 to 400,345">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
