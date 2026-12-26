# WatchFeed · the feed type screen

✅ **Holds.** After tapping the Feed row on Main at 8:59, Feed type reads "Feed · 8:59 PM" over Breast, Bottle, Food and Just the time. Right after the tap all four read "button, disabled", and a tap on Breast within the half second did nothing (still on Feed type). Once the clock stepped past 500 ms all four read as plain, enabled buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed type screen
Given the watch's Main
When the parent taps the Feed row
Then Feed type reads "Feed · " and the time of the tap, over Breast, Bottle, Food and Just the time
And for half a second none of them can be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. after: click at 227,270<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,270">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="the feed type screen: the final screen">
