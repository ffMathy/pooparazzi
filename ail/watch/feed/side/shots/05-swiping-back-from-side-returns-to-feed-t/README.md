# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From a freshly opened Side with nothing ticked, the first swipe right (the simulator's Back, which its help text defines as "a swipe right") brought Feed type back with no Logged screen. The second returned to Main, whose Feed row still reads "No feeds yet" (screen reader: "Feed. No feeds yet"). A mouse drag across the watch tried first did not register as a swipe, so the gesture itself was performed only through the Back control.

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

- phone and watch reset with the phone's New: US, so no feeds were logged
- Feed tapped at 9:53 PM, then Breast, to open Side with nothing ticked

**Steps** (9)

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

7. after: drag from 70,326 to 430,326<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 70,326 to 430,326">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
