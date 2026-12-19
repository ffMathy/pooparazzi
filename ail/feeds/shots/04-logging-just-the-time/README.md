# Feeds · logging just the time

✅ **Holds.** The Feed sheet has closed and Home shows again. The Lamp reads "Last fed" over "just now", with the feed's time "2:18 PM" and no type after it (no "· Food"). The screen reader reads "Last feed, just now, at 2:18 PM". Today counts the new feed (2 feeds; one was left by the earlier scenario).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a feed with no type, logged at 2:18 PM with Just the time

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging just the time: the final screen">
