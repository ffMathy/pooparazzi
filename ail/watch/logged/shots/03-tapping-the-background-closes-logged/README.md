# WatchLogged · tapping the background closes logged

✅ **Holds.** After one tap on Logged's background (about 1.7 s after it appeared, before its five-second auto-close), Main is back with the Feed row, the Diaper row and "Start sleep". The Feed row reads "just now", spoken "Last feed, food, just now, at 7:01 PM", and the watch shows 7:01, so it is within the feed's minute.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 7:01 PM, with the previous feed 1h07m old
- the step clock set to 0.85 s a step, to tap after Logged's first second

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

**The screen it ended on**, after: click at 60,430

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
