# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** Tapping the Lamp opened "Edit feed" with Time at 1:35 PM, Today (the feed was logged at 13:35, 15 minutes before 13:50), and with Delete, Cancel and Save all shown.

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
- a new US install with one feed logged 15 minutes ago (Fri 25 Dec 1:35 PM), just the time, no type

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,489">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 161,184<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 161,184">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
