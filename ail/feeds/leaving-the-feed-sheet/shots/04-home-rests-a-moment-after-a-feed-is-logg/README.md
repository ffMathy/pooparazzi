# LeavingTheFeedSheet · Home rests a moment after a feed is logged

❌ **Does not hold.** On this run I logged a feed by tapping Food (step 31). I tapped Feed again one 0.3 s step after the sheet closed (step 33), and nothing opened, which matches "Then nothing opens". I then let the clock run to about 1.5 s after the log and tapped Feed again (step 36). Two steps later (steps 37 and 38) Home still shows no sheet: only the Lamp "Last fed · just now · 2:47 PM · Food", the card "Food · Already logged at 2:47 PM" and the Feed, Diaper and Start sleep buttons. The scenario says "a second later Feed opens the sheet". The how says the buttons ignore taps for only 600 ms once the sheet has closed. In an earlier run, a Feed tap about 1.2 s after the log also opened nothing; only a tap about 2 s after the log opened the sheet. So Feed stays unresponsive well past a second after the log.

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

- two feeds logged with Food at 2:47 PM, each through the Feed sheet

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 776,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 776,712">

3. after: click at 776,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 776,712">

4. after: click at 650,400<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 650,400">

5. after: click at 150,335<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 150,335">

6. after: click at 650,450<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 650,450">

7. after: click at 650,450<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 650,450">

8. after: click at 650,450<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 650,450">

9. after: click at 650,450<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 650,450">

10. after: click at 150,335<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 150,335">

11. after: click at 650,450<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 650,450">

**The screen it ended on**, after: click at 650,450

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
