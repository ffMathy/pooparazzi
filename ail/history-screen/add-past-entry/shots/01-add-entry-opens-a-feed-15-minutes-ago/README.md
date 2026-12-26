# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After one tap on Add entry from History on a new install, the sheet "Add past entry" shows "Today · Sat 26 Dec", with Sleep, Feed and Diaper and Feed picked. "Type · Optional" offers Breast, Bottle and Food with Breast picked, and "Side · Optional" offers Left, Right and "No side". The Time block reads "Today" and 3:45 PM, 15 minutes before the phone's clock (4:00 PM in the shade), with −5m, −1m, +1m and +5m, then Cancel and Save.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,26">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 258,712">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
