# AddPastEntry · Add entry opens a feed 15 minutes ago

✅ **Holds.** After one tap on Add entry on a new install's History, "Add past entry" opened on "Today · Wed 23 Dec" with Sleep, Feed and Diaper, Feed checked. "Type · Optional" offers Breast (checked), Bottle and Food; "Side · Optional" shows Left, Right and "No side". The Time block reads "Today" and 7:38 PM, which fits 15 minutes before the tap at about 7:53 PM (home showed about 7:52 PM a few actions earlier; the phone's clock is not visible on this screen). Below it are −5m, −1m, +1m and +5m, then Cancel and Save.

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

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,26">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

**The screen it ended on**, after: click at 243,654

<img src="final.png" width="512" alt="Add entry opens a feed 15 minutes ago: the final screen">
