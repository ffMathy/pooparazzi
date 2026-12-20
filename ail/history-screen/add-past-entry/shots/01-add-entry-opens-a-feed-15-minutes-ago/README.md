# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After tapping Add entry on History, the sheet titled "Add past entry" opens on "Today · Sun 20 Dec". It shows the group Sleep | Feed | Diaper with Feed picked (check mark, filled). "Type · Optional" offers Breast, Bottle and Food with Breast picked. "Side · Optional" offers Left and Right, with "No side" shown. The Time block reads the "Today" chip and 12:52 AM, which is 15 minutes before now: the earlier probing with ±m and the future-time error put now at about 1:07 AM. Below it are −5m, −1m, +1m and +5m, then Cancel and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Add entry opens a feed 15 minutes ago
Given a new install, on History
When the parent taps Add entry
Then "Add past entry" opens on "Today ·" and today's short date, with Sleep, Feed and Diaper, Feed picked
And "Type · Optional" offers Breast, Bottle and Food with Breast picked, and "Side · Optional" Left, Right and "No side"
And the Time block reads "Today" and the time 15 minutes ago, with −5m, −1m, +1m and +5m, then Cancel and Save
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: scroll down at 640,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,300">

8. after: scroll up at 640,200<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 640,200">

9. after: click at 266,364<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 266,364">

10. after: click at 266,364<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 266,364">

11. after: click at 266,364<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 266,364">

12. after: click at 196,364<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 196,364">

13. after: click at 266,364<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 266,364">

14. after: click at 60,614<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 60,614">

**The screen it ended on**, after: click at 243,654

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
