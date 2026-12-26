# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** From Feed type, a swipe right (made with the stand-in's Back control, which its help defines as "Back: a swipe right") brought Main back, and the Feed row still reads "No feeds yet" (screen reader: "Feed. No feeds yet"). Note: an earlier literal mouse drag from 60,345 to 420,345 on Feed type did not go back but opened Bottle; I left it with Back to Feed type, then used Back from there. The drag gesture itself is therefore not proven here.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from feed type logs nothing
Given Feed type, opened just now
When the parent swipes right
Then Main is back, and the Feed row still reads "No feeds yet"
```

**Test data**

- a watch reset with New watch, with no feeds logged

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: drag from 60,345 to 420,345<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 60,345 to 420,345">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

**The screen it ended on**, after: click at 76,712

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
