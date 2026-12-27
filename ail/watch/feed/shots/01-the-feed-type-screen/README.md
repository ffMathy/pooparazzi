# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on Main opened Feed type, titled "Feed · 12:21 AM", the time of the tap (the watch's clock reads 12:21), over Breast, Bottle, Food and Just the time. In the watched screens all four were dimmed and read "button, disabled" at 0.3 s and 0.5 s, then enabled at 0.7 s. The second tap of a double-click, landing on Breast, was ignored: Feed type stayed and no Side screen opened.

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

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. 👁 watched, 0.3 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.3 s after click at 227,271">

4. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,271">

5. 👁 watched, 0.8 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.8 s after click at 227,271">

6. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,271">

7. 👁 watched, 1.3 s after click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,271">

8. 👁 watched, scroll down at 227,400<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 227,400">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 76,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 76,712">

11. 👁 watched, 0.3 s after double-click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.3 s after double-click at 227,271">

12. 👁 watched, 0.5 s after double-click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.5 s after double-click at 227,271">

13. 👁 watched, 0.7 s after double-click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after double-click at 227,271">

14. 👁 watched, 0.9 s after double-click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.9 s after double-click at 227,271">

15. 👁 watched, 1.1 s after double-click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after double-click at 227,271">

16. 👁 watched, 1.3 s after double-click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after double-click at 227,271">

17. 👁 watched, 1.5 s after double-click at 227,271<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.5 s after double-click at 227,271">

18. 👁 watched, 1.7 s after double-click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after double-click at 227,271">

19. 👁 watched, 1.9 s after double-click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.9 s after double-click at 227,271">

20. 👁 watched, 2.1 s after double-click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after double-click at 227,271">

**The screen it ended on**, after: double-click at 227,271

<img src="final.png" width="512" alt="the feed type screen: the final screen">
