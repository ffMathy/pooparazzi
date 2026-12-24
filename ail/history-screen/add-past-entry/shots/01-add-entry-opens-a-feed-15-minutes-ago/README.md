# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After tapping Add entry on a new install's History, the sheet "Add past entry" opened on "Today · Thu 24 Dec" with Sleep, Feed and Diaper, Feed picked (checked). "Type · Optional" offers Breast, Bottle and Food with Breast picked, and "Side · Optional" shows Left, Right and "No side". The Time block reads "Today" and 5:55 AM, which fits 15 minutes before about 6:10 AM (the app showed synced 6:09 AM just after the install, a few steps before the tap; the phone's exact time at the tap isn't shown on this screen). Below it are −5m, −1m, +1m and +5m, then Cancel and Save.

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

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 1.1 s after click at 243,654<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 243,654">

8. 👁 watched, 2.1 s after click at 243,654<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 243,654">

**The screen it ended on**, after: click at 243,654

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
