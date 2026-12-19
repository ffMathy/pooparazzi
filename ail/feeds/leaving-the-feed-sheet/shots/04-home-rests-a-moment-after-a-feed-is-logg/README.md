# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** I logged a feed with Food; Home then read "Last fed · just now · Food" and "Today: 1 feed". I tapped Feed again at once, one clock step after the log, and nothing opened on the screens I watched. After one more clock step, about a second after the log, tapping Feed opened the sheet. It now shows "Feed", "11:03 PM" and Cancel, with Breast, Bottle, Food and Just the time.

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

- a feed logged with Food at 11:03 PM on a newly installed US phone

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,552<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,552">

3. after: click at 788,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 788,712">

4. after: click at 788,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 788,712">

5. after: click at 918,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 918,712">

6. 👁 watched, 0.6 s after click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 85,552">

7. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 85,552">

8. 👁 watched, click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 85,552">

9. 👁 watched, 0.6 s after click at 85,552<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 85,552">

10. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 85,552">

11. 👁 watched, 1.6 s after click at 85,552<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 85,552">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
