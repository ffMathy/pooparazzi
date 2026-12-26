# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After Food was logged (Lamp "just now", "9:41 AM · Food") and the sheet had closed, tapping Feed at once opened nothing: Home stayed without a sheet over three 0.3 s steps. Tapping Feed again about a second later opened the sheet, which now shows "Feed 9:41 AM" with Breast, Bottle, Food and Just the time.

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

- a feed logged with Food at 9:41 AM, just before the at-once Feed tap
- the phone's clock stepped at 0.3 s a step

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 710,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 710,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 159,576<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,576">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
