# WatchFeed · the feed type screen

✅ **Holds.** With the clock in real time, Main read 8:57 when the Feed row was tapped, and Feed type opened reading "Feed · 8:57 PM" over Breast, Bottle, Food and Just the time (the last partly below the fold, and listed by the screen reader). All four were dimmed and read as "button, disabled" on the watched screens at 0.3 s and 0.6 s after the tap, and were enabled on the one at 0.8 s, which fits half a second from when the screen appeared. In an earlier try, a tap on Breast while the rows were disabled did nothing. Earlier titles reading 8:55 PM against a clock of 8:56 to 8:57 appeared only while the test window's clock was being stepped, not in real time.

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

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,264<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,264">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: click at 226,430<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 226,430">

10. after: click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 75,712">

11. 👁 watched, 0.3 s after click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.3 s after click at 227,271">

12. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,271">

13. 👁 watched, 0.8 s after click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.8 s after click at 227,271">

14. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,271">

15. 👁 watched, 1.3 s after click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 227,271">

16. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,271">

**The screen it ended on**, after: click at 227,271

<img src="final.png" width="512" alt="the feed type screen: the final screen">
