# HomeLamp · the Lamp just after a feed

✅ **Holds.** After logging a feed now with Just the time, the Lamp shows the label "Last fed" over the hero "just now" and the line "3:04 AM" (the feed's time, after the history icon). TalkBack reads it as "Last feed, just now, at 3:04 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp just after a feed
Given a feed logged now with Just the time
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) and the feed's time
And it is spoken "Last feed, just now, at" the feed's time
```

**Test data**

- a feed logged now (3:04 AM) with Just the time

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the Lamp just after a feed: the final screen">
