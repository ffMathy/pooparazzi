# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From Side, opened just now with nothing ticked, the first swipe right (the harness's Back, which it defines as "a swipe right") brought back Feed type, "Feed · 12:57 PM", with no Logged screen. The second returned to Main, whose Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged. Note: a mouse drag from 60,326 to 420,326 on Side did nothing before Back was used, so the literal drag gesture was not proven.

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

- a watch reset with New watch, with no feeds or diapers logged
- a feed started at 12:57 PM with Breast chosen, left unsaved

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

5. after: drag from 60,326 to 420,326<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 60,326 to 420,326">

6. after: click at 76,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 76,712">

**The screen it ended on**, after: click at 76,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
