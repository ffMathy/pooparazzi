# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** From Feed type opened just before (title "Feed · 9:02 PM"), one swipe right, made with the Back control the app describes as "a swipe right", brought Main back with its Feed, Diaper and Start sleep controls. The Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged. An earlier mouse drag across the watch acted as a tap on Bottle instead of a swipe, so the Back control was used for the swipe.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from feed type logs nothing
Given Feed type, opened just now
When the parent swipes right
Then Main is back, and the Feed row still reads "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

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

6. after: click at 76,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 76,712">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

**The screen it ended on**, after: click at 76,712

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
