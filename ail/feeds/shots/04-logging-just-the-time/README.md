# Feeds · logging just the time

✅ **Holds.** After tapping Just the time the sheet closed and Home shows again. The Lamp reads "Last fed" over "just now" with the time line "2:17 AM" and no type. TalkBack reads "Last feed, just now, at 2:17 AM", also with no type.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a feed logged with Just the time at 2:17 AM (Today now counts 2 feeds, including one left by an earlier scenario)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="logging just the time: the final screen">
