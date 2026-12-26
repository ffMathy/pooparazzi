# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** Tapping the Lamp opened "Edit feed" (Today · Sat 26 Dec) with Time at 3:27 PM, the time of the feed logged 15 minutes before 15:42, and with Delete, Cancel and Save shown.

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
- a feed with just the time, logged 15 minutes ago (Sat 26 Dec 15:27) on a new US install

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

**The screen it ended on**, after: click at 160,184

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
