# LeavingTheFeedSheet · Home rests a moment after a feed is logged

❌ **Does not hold.** Food was logged: the Lamp reads "Last feed, food, just now, at 1:45 PM". The very next tap on Feed opened a fresh Feed sheet. It already shows "Feed · 1:45 PM" 0.6 s after the tap, its choices still disabled while it opens, and it is fully open by 1.1 s. The scenario says "Then nothing opens": after a feed is logged, Feed should ignore taps for 600 ms once the sheet has closed. Caveat: in this test phone's clock that tap landed about 0.85 s after the Food tap. That is within a second, but I can't tell from the screens how much of that time the sheet's closing animation took before the 600 ms began.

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

- a feed logged with Food at 1:45 PM on a freshly installed app (New: US)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 98,575<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 98,575">

4. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 85,553">

5. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 85,553">

6. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
