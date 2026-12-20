# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After logging Food (step 8), the Feed tap right after it (step 10) opened nothing, as step 11 showed. After about 1 s of steps at 0.3 s each, Feed was tapped again (step 14), and the Feed sheet ("Feed 00:20", with Cancel, nudges, Breast/Bottle/Food/Just the time) is now open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Home rests a moment after a feed is logged
Given a feed logged with Food a moment ago
When the parent taps Feed again at once
Then nothing opens
And a second later Feed opens the sheet
```

**Test data**

- feeds logged with Food on the New: UK baby, the latest at 00:20 ('Last fed just now · 00:20 · Food')

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. after: click at 918,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 918,712">

5. after: click at 787,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 787,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 918,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
