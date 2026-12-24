# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged open for a food feed at 3:27 AM and its arc about a third drained (past its first second), one tap on the background closed it. Main was back on the first watched screen, well before the five-second window could run out. The Feed row reads "just now" with the watch at 3:27, and the screen reader reads "Last feed, food, just now, at 3:27 AM", so the feed was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 3:27 AM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.3 s after wait 0.1 s<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.3 s after wait 0.1 s">

3. 👁 watched, 0.6 s after wait 0.1 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after wait 0.1 s">

4. 👁 watched, 0.8 s after wait 0.1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.8 s after wait 0.1 s">

5. 👁 watched, 1.1 s after wait 0.1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 0.1 s">

6. 👁 watched, 1.3 s after wait 0.1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after wait 0.1 s">

7. 👁 watched, 1.5 s after wait 0.1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.5 s after wait 0.1 s">

**The screen it ended on**, after: wait 0.1 s

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
