# WatchFeed · the feed type screen

✅ **Holds.** Tapping Main's Feed row at 11:59 opened Feed type titled "Feed · 11:59 AM", the time of the tap, over Breast, Bottle, Food and, after scrolling, Just the time. Straight after it opened all four targets read disabled and a tap on Breast was ignored (Feed type stayed, Side did not open); after the half second all four became enabled.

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

**Steps** (11)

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

6. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after wait 1 s">

7. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after wait 1 s">

8. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after wait 1 s">

9. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after wait 1 s">

10. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after wait 1 s">

11. 👁 watched, scroll down at 227,376<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 227,376">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the feed type screen: the final screen">
