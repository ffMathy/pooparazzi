# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** After tapping the Lamp, the "Edit feed" sheet is open. Its Time reads "5:31 AM", the time of the feed logged 15 minutes ago (the log line says "now Sun 20 Dec 05:46: feed Sun 20 Dec 05:31"). The sheet shows the Delete button at the top right, and Cancel and Save at the bottom.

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
- a new US install with one feed logged 15 minutes ago (05:31) with Just the time

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,525">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
