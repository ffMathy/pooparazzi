# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** Tapping the Lamp opened the "Edit feed" sheet. Its Time reads "8:51 PM", the feed's time; the Lamp was spoken "Last feed, 15 minutes ago, at 8:51 PM". The sheet has a Delete button at the top, and Cancel and Save at the bottom.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp opens the last feed
Given a feed logged 15 minutes ago with Just the time
When the parent taps the Lamp
Then "Edit feed" opens with Time at the feed's time, Delete, Cancel and Save
```

**Test data**

- a feed logged with Just the time at 8:51 PM, 15 minutes before now, on a new US install

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
