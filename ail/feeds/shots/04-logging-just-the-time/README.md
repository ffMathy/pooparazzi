# Feeds · logging just the time

✅ **Holds.** After one tap on Just the time, the Feed sheet closed and Home shows the Lamp reading "Last fed" over "just now" with the feed's time "4:00 AM" and no type beside it; the screen reader list says "Last feed, just now, at 4:00 AM" and has no sheet lines left.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a fresh US install with onboarding skipped and nothing logged
- one feed with no type, logged at 4:00 AM with Just the time

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging just the time: the final screen">
