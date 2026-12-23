# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With a sleep running since 1:28 PM, the first row read "Last fed" over "15m · 1:13 PM", then "16m · 1:13 PM" once the minute turned. Tapping it opened "Edit feed" for Today, Wed 23 Dec, at 1:13 PM, the time the feed was logged for, with no type selected.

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
- a feed with just the time, logged 15 minutes ago (Wed 23 Dec, 1:13 PM)
- a sleep started now (1:28 PM) with the sleep button, still running

**Steps** (24)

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

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 159,378">

13. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,378">

14. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 159,378">

15. 👁 watched, click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 234,648">

16. 👁 watched, 0.6 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 234,648">

17. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 234,648">

18. 👁 watched, 1.6 s after click at 234,648<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 234,648">

19. 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

20. 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

21. 👁 watched, click at 159,311<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 159,311">

22. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,311">

23. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 159,311">

24. 👁 watched, 3.1 s after click at 159,311<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 159,311">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
