# WatchLogged · tapping the background closes logged

✅ **Holds.** After tapping Logged's background (past its first second), Main was back within 0.6 s, with the Feed, Diaper and Start sleep controls. The Feed row reads "just now" (spoken "Last feed, food, just now, at 11:47 AM") while the watch clock shows 11:47, so the feed was kept and is within its minute.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 11:47 AM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 90,240<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 90,240">

3. 👁 watched, 1.1 s after click at 90,240<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 90,240">

4. 👁 watched, 1.6 s after click at 90,240<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 90,240">

**The screen it ended on**, after: click at 90,240

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
