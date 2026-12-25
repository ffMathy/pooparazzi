# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on Main at 3:57 opened Feed type, titled "Feed · 3:57 AM", over Breast, Bottle, Food and Just the time (the last partly below the fold, and listed in full by the screen reader). Right after it opened, all four were read as disabled, and a tap on Food within that half second did nothing: Feed type is still showing and no Logged screen opened. With the clock stepped on, all four are now read as enabled buttons.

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

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the feed type screen: the final screen">
