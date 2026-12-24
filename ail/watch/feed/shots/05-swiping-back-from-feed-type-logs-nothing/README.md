# WatchFeed · swiping back from feed type logs nothing

✅ **Holds.** From Feed type, opened by tapping the Feed row, a swipe right (made with the harness's Back, which its help text defines as "a swipe right") brought Main back: the Feed row reads "No feeds yet", the screen reader reads "Feed. No feeds yet", and it stayed so for the 2 seconds watched. Note: an earlier mouse drag from left to right across Feed type was not taken as a swipe and left Feed type open, so the literal drag gesture was not proven here.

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

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.6 s after drag from 60,320 to 420,320<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after drag from 60,320 to 420,320">

5. 👁 watched, 1.1 s after drag from 60,320 to 420,320<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after drag from 60,320 to 420,320">

6. 👁 watched, 1.6 s after drag from 60,320 to 420,320<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after drag from 60,320 to 420,320">

7. 👁 watched, click at 76,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 76,712">

8. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 76,712">

9. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 76,712">

10. 👁 watched, 1.6 s after click at 76,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 76,712">

11. 👁 watched, 2.1 s after click at 76,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 76,712">

**The screen it ended on**, after: drag from 60,320 to 420,320

<img src="final.png" width="512" alt="swiping back from feed type logs nothing: the final screen">
