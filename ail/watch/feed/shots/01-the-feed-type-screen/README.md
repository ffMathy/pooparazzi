# WatchFeed · the feed type screen

✅ **Holds.** After the tap on Main's Feed row at 5:52, Feed type reads "Feed · 5:52 AM" over Breast, Bottle, Food and Just the time (the last is partly below the fold, and the screen reader list names it in full). In the watched screens at 0.3 s and 0.5 s all four are dimmed and read "button, disabled"; from 0.7 s they are enabled. The second tap of the double tap, which landed where Breast is, opened nothing: Feed type stayed open.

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

2. 👁 watched, 0.3 s after double-click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.3 s after double-click at 227,271">

3. 👁 watched, 0.5 s after double-click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after double-click at 227,271">

4. 👁 watched, 0.7 s after double-click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after double-click at 227,271">

5. 👁 watched, 0.9 s after double-click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after double-click at 227,271">

6. 👁 watched, 1.1 s after double-click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after double-click at 227,271">

7. 👁 watched, 1.3 s after double-click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after double-click at 227,271">

8. 👁 watched, 1.5 s after double-click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.5 s after double-click at 227,271">

9. 👁 watched, 1.7 s after double-click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after double-click at 227,271">

10. 👁 watched, 1.8 s after double-click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.8 s after double-click at 227,271">

11. 👁 watched, 2.1 s after double-click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after double-click at 227,271">

**The screen it ended on**, after: double-click at 227,271

<img src="final.png" width="512" alt="the feed type screen: the final screen">
