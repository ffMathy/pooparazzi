# WatchLogged · tapping the background closes logged

✅ **Holds.** After Logged ("Food at 5:30 AM") had been up for over a second, one tap on its background brought Main back: the Feed row reads "just now" (spoken "Last feed, food, just now, at 5:30 AM") with the clock still at 5:30, above "No diapers yet" and "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 5:30 AM

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 95,260

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
