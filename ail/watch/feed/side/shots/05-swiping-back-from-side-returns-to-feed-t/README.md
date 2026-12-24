# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From Side, just opened with nothing ticked, the first swipe right (the panel's Back control, which it describes as "a swipe right", because a mouse drag did nothing) brought back Feed type ("Feed" over 8:01 AM) with no Logged screen. The second returned to Main, where the Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged.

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

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 227,264<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,264">

7. after: drag from 60,345 to 420,345<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 60,345 to 420,345">

8. after: click at 76,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 76,712">

**The screen it ended on**, after: click at 76,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
