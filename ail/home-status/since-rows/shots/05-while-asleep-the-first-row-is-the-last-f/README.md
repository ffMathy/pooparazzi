# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep running, the first row read "Last fed" over "15m · 10:02 PM" right after the sleep started, then "16m · 10:02 PM" once the minute turned. Tapping it opened "Edit feed" (Today · Sat 26 Dec) with the time 10:02 PM, the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- typed “feed 15m”
- a feed with just the time, logged 15 minutes ago (Sat 26 Dec 10:02 PM) through the Logs box 'feed 15m' and New: US
- a running sleep started at 10:17 PM with the app's sleep button

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 600,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m” at 600,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 600,489">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,378">

12. 👁 watched, click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 233,647">

13. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 233,647">

14. 👁 watched, wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 1 s">

15. 👁 watched, click at 159,311<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,311">

16. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,311">

17. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
