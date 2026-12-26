# WatchLogged · tapping the background closes logged

✅ **Holds.** After one tap on Logged's background, about 1.7 s after it appeared (before its five-second close), Main is back with the Feed row, Diaper row and "Start sleep". The Feed row reads "1m" at 11:15 for the feed logged at 11:14 AM, which is the time since the feed in clock minutes; the screen reader says "Last feed, food, 1 minute ago, at 11:14 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 11:14 AM, with no earlier feeds, diapers or sleep

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

**The screen it ended on**, after: click at 75,270

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
