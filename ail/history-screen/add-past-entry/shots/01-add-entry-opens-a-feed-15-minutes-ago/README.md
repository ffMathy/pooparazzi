# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After tapping Add entry on an empty History, the "Add past entry" sheet shows "Today · Wed 23 Dec" and Sleep, Feed and Diaper with Feed picked. "Type · Optional" offers Breast, Bottle and Food with Breast picked, and "Side · Optional" offers Left and Right with "No side" below. The Time block reads "Today" and 5:21 PM, 15 minutes before the phone's clock (5:36 PM in the shade), with −5m, −1m, +1m and +5m, then Cancel and Save.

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

4. after: click at 243,654<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 243,654">

5. after: click at 257,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 257,712">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
