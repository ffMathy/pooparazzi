# WatchFeed · the feed type screen

✅ **Holds.** Tapping Main's Feed row at 1:34 opened Feed type, titled "Feed · 1:34 AM", over Breast, Bottle, Food and Just the time (all four are listed in that order, and scrolling shows Just the time under Food). Right after the tap all four read "button, disabled", and a tap on Breast within that half second was ignored: Feed type stayed and Side did not open. Afterwards all four read as enabled buttons.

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

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. 👁 watched, 0.5 s after click at 227,264<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,264">

7. 👁 watched, 0.9 s after click at 227,264<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,264">

8. 👁 watched, 1.3 s after click at 227,264<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,264">

9. 👁 watched, 1.7 s after click at 227,264<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after click at 227,264">

10. 👁 watched, scroll down at 227,400<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 227,400">

11. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after scroll down at 227,400">

12. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after scroll down at 227,400">

13. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: click at 227,264

<img src="final.png" width="512" alt="the feed type screen: the final screen">
