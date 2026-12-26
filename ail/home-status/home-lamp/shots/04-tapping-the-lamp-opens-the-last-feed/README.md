# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** Tapping the Lamp opened "Edit feed" with Time at 4:20 AM (Today), the time of the feed logged 15 minutes before 04:35, and it shows Delete, Cancel and Save.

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
- a feed with just the time, logged 15 minutes ago (Sat 26 Dec 04:20, now 04:35), on a new US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 600,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 162,185

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
