# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep running, the first row read "Last fed" over "15m · 1:39 PM" right after the sleep started, then "16m · 1:39 PM" once the minute turned. Tapping it opened "Edit feed" for Today · Fri 25 Dec at 1:39 PM, the feed's time.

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
- a feed with just the time, logged 15 minutes ago (Fri 25 Dec 1:39 PM, phone time 1:54 PM)
- a sleep started at 1:54 PM with the app's sleep button, still running

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 630,490">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,641">

10. 👁 watched, 3.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,378">

13. 👁 watched, click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 234,647">

14. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 234,647">

15. 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

16. 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

17. 👁 watched, click at 159,311<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,311">

18. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,311">

19. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
