# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on Main at 12:06 opened Feed type, titled "Feed · 12:06 PM", over Breast, Bottle, Food and Just the time (the last is below the fold, as the look says, and the screen reader lists it). Right after it opened, all four buttons read as disabled. A tap on Bottle at that moment was ignored: Feed type stayed open through all six watched screens. The buttons then read as plain, enabled buttons.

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

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,270<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,270">

4. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,376">

5. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,376">

6. 👁 watched, 1.6 s after click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,376">

7. 👁 watched, 2.1 s after click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,376">

8. 👁 watched, 2.6 s after click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,376">

9. 👁 watched, 3.1 s after click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,376">

**The screen it ended on**, after: click at 227,376

<img src="final.png" width="512" alt="the feed type screen: the final screen">
