# HomeLamp · the Lamp just after a feed

✅ **Holds.** After logging a feed with Just the time at 1:21 PM, the Lamp reads "Last fed" over "just now" and "1:21 PM", and the screen reader list has "Last feed, just now, at 1:21 PM", matching the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp just after a feed
Given a feed logged now with Just the time
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) and the feed's time
And it is spoken "Last feed, just now, at" the feed's time
```

**Test data**

- a feed logged now (1:21 PM) with Just the time, on a fresh US install

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: scroll down at 160,660<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,660">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the Lamp just after a feed: the final screen">
