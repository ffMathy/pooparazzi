# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From Side, just opened with nothing ticked, the first swipe right (the simulator's Back, which its legend defines as "a swipe right"; a mouse drag across the screen did nothing) brought Feed type back with nothing logged. The second returned to Main, whose Feed row still reads "No feeds yet" (screen reader: "Feed. No feeds yet").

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

- phone and watch reset with the phone's New, so no feeds were logged
- Side opened from Main by tapping Feed at 6:06 PM, then Breast, with no side ticked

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

8. after: click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
