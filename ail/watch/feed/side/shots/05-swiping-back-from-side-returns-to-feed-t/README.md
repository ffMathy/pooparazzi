# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From Side, just opened by tapping Breast, the first swipe right (made with the app's Back control, which the app describes as a swipe right, after a mouse drag across the watch did nothing) returned to Feed type, "Feed · 9:08 PM", with nothing logged. The second swipe right returned to Main, whose Feed row still reads "No feeds yet", spoken "Feed. No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from side returns to feed type
Given Side, opened just now
When the parent swipes right
Then Feed type is back, and nothing is logged
And a second swipe right returns to Main, its Feed row still reading "No feeds yet"
```

**Test data**

- a new watch with no feeds or diapers logged
- a feed begun at 9:08 PM and taken to Side with Breast, left unsaved with no side ticked

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,264<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,264">

5. after: drag from 60,345 to 420,345<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 60,345 to 420,345">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
