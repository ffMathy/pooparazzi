# Feeds · logging just the time

✅ **Holds.** After tapping Just the time the Feed sheet closed. The Lamp reads "Last fed" over "1 m" with "10:41 PM" under it and no type (no "· Food"); the screen reader reads "Last feed, 1 minute ago, at 10:41 PM". The clock's minute had moved past the feed's 10:41, so it shows 1 m rather than "just now". Today counts 1 feed. The "Couldn't save" banner is the harness's note about missing Play services, which the scenario doesn't mention.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- one feed with no type, logged at 10:41 PM from the Feed sheet with Just the time

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="logging just the time: the final screen">
