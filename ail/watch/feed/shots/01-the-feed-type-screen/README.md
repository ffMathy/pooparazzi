# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on Main at 9:02 AM opened Feed type, titled "Feed · 9:02 AM" over Breast, Bottle, Food and Just the time. With the clock stepped, a tap on Food right after it opened was ignored (still on Feed type, choices disabled). After 0.6 s of stepped time the same tap worked and opened Logged, "Food at 9:02 AM", so the choices were blocked only at first.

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

- a food feed logged on the watch at 9:02 AM, by the second Food tap that showed the choices work after the half second

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.3 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.3 s after click at 227,271">

3. 👁 watched, 0.5 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,271">

4. 👁 watched, 0.7 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 227,271">

5. 👁 watched, 0.9 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,271">

6. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,271">

7. 👁 watched, 1.3 s after click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,271">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 76,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 76,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,484">

14. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,484">

15. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the feed type screen: the final screen">
