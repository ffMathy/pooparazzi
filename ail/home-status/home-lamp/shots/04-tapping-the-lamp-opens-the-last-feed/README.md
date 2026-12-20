# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** After tapping the Lamp (spoken "Last feed, 15 minutes ago, at 12:31 AM"), the "Edit feed" sheet opened. It shows Time "12:31 AM", the feed's logged time 00:31, with a Delete button at the top right and Cancel and Save at the bottom.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp opens the last feed
Given a feed logged 15 minutes ago with Just the time
When the parent taps the Lamp
Then "Edit feed" opens with Time at the feed's time, Delete, Cancel and Save
```

**Test data**

- typed “feed 15m”
- a fresh US install with one feed (just the time) logged 15 minutes ago, at Sun 20 Dec 00:31

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
