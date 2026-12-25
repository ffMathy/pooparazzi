# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After one tap on Add entry, "Add past entry" is open on "Today · Fri 25 Dec" with Sleep, Feed and Diaper, Feed picked. "Type · Optional" offers Breast, Bottle and Food with Breast picked, and "Side · Optional" shows Left, Right and "No side". The Time block reads "Today" and 7:43 AM, with −5m, −1m, +1m and +5m, then Cancel and Save. The phone's clock read 7:59 AM when I opened the shade one step after the sheet opened. The clock runs in real time, so I take the extra minute as time passing between the two steps, with the sheet opened at about 7:58 AM; I did not read the clock at the moment of the tap.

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

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,26">

3. after: click at 243,654<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 243,654">

4. after: click at 258,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 258,712">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
