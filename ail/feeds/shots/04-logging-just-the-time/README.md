# Feeds · logging just the time

✅ **Holds.** After tapping Just the time, the Feed sheet closed. The Lamp reads "Last fed" over "1 m", the clock minutes since the feed (the clock runs in real time, so a minute passed over the steps), with the feed's time "6:33 PM" and no type. TalkBack reads "Last feed, 1 minute ago, at 6:33 PM", with no type in it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a feed with no type, logged with Just the time at 6:33 PM (an earlier scenario had already logged a Food feed, so Today shows 2 feeds)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging just the time: the final screen">
