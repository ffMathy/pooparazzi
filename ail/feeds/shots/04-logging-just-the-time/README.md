# Feeds · logging just the time

✅ **Holds.** After tapping Just the time, the sheet closed and Home shows again. The Lamp reads "Last fed" over "just now", with the time line "11:54 AM" and no " · Food" or other type after it. The screen reader reads "Last feed, just now, at 11:54 AM", also with no type. Today now counts 2 feeds; one was already logged by the earlier scenario.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a feed with no type at 11:54 AM, logged with Just the time

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="logging just the time: the final screen">
