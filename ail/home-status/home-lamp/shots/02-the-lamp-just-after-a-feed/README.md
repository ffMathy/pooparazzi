# HomeLamp · the Lamp just after a feed

✅ **Holds.** Right after logging a feed with Just the time, the Lamp reads "Last fed" over "just now" and the feed's time "3:56 PM". The screen reader speaks it as "Last feed, just now, at 3:56 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp just after a feed
Given a feed logged now with Just the time
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) and the feed's time
And it is spoken "Last feed, just now, at" the feed's time
```

**Test data**

- a feed logged at 3:56 PM with Just the time

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="the Lamp just after a feed: the final screen">
