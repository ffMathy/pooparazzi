# HomeLamp · tapping the Lamp opens the last feed

✅ **Holds.** After one tap on the Lamp, the "Edit feed" sheet opened with Time at 7:31 PM (Today · Fri 25 Dec), the time of the feed logged at 19:31, 15 minutes before 19:46. No type is selected, as for Just the time, and Delete, Cancel and Save are all shown.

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
- a feed with just the time, logged 15 minutes ago (Fri 25 Dec 19:31, now 19:46), on a new US install

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,183<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,183">

6. 👁 watched, 1.1 s after click at 160,183<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,183">

7. 👁 watched, 2.1 s after click at 160,183<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,183">

8. 👁 watched, 3.1 s after click at 160,183<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 160,183">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
