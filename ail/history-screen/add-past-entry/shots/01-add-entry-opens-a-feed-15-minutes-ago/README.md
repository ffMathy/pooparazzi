# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After tapping Add entry, a sheet titled "Add past entry" opened on "Today · Mon 21 Dec". It showed Sleep | Feed | Diaper with Feed picked (checked). "Type · Optional" offered Breast, Bottle and Food with Breast picked. "Side · Optional" offered Left, Right and "No side". The Time block read "Today" with 2:52 PM, the chips −5m, −1m, +1m and +5m, and Cancel and Save below. To check 2:52 PM was 15 minutes ago, I stepped the time up with the chips. At 3:09 PM the sheet now says "3:09 PM hasn't happened yet. Log it for yesterday?", so the phone's time is about 3:08 PM. That puts 2:52 PM at about now − 15m, allowing for the minute or so that passed while probing. The time shown on this final screen was changed by that probing.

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

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: scroll down at 640,150<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,150">

8. after: scroll up at 640,130<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 640,130">

9. after: click at 267,364<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 267,364">

10. after: click at 267,364<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 267,364">

11. after: click at 267,364<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 267,364">

12. after: click at 196,364<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 196,364">

**The screen it ended on**, after: click at 196,364

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
