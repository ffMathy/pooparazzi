# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on the watch's Main at 2:46 opened Feed type, which reads "Feed · 2:46 AM" over Breast, Bottle, Food and Just the time (the screen reader lists all four, and Just the time was seen in full after scrolling). On the 0.3 s step clock, all four were disabled right after the Feed tap, and a tap on Food within the half second did nothing: Feed type stayed and no Logged screen appeared. After one more step the buttons became enabled.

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

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 951,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 951,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 955,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 955,712">

7. after: scroll down at 227,380<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,380">

8. after: scroll up at 227,380<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 227,380">

**The screen it ended on**, after: scroll up at 227,380

<img src="final.png" width="512" alt="the feed type screen: the final screen">
