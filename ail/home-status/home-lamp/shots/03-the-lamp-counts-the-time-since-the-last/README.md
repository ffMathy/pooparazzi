# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Right after the feed was logged (clock 17:40, feed 16:25) the Lamp read "1h 15m" over "4:25 PM · Left → Right", spoken "Last feed, breast, left then right, 1 hour 15 minutes ago, at 4:25 PM". After 1 minute passed it reads "1h 16m" over the same "4:25 PM · Left → Right", spoken "Last feed, breast, left then right, 1 hour 16 minutes ago, at 4:25 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- typed “breast 1h15m”
- typed “at 17:40; breast 1h15m”
- a new US install with the phone's clock started at 17:40 on Sun 27 Dec
- a breast feed logged 1h15m earlier, at 4:25 PM, Left then Right

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 630,444">

3. 👁 watched, 2.2 s after click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 357,712">

4. 👁 watched, 4.2 s after click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 357,712">

5. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 357,712">

6. 👁 watched, 8.2 s after click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 357,712">

7. 👁 watched, type “at 17:40; breast 1h15m” at 630,444<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, type “at 17:40; breast 1h15m” at 630,444">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: click at 957,453<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 957,453">

10. after: type “at 17:40; breast 1h15m” at 630,444<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “at 17:40; breast 1h15m” at 630,444">

11. 👁 watched, 1.2 s after click at 357,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 357,712">

12. 👁 watched, 2.2 s after click at 357,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.2 s after click at 357,712">

13. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.2 s after click at 357,712">

14. 👁 watched, 4.2 s after click at 357,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.2 s after click at 357,712">

15. 👁 watched, 5.2 s after click at 357,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.2 s after click at 357,712">

16. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.2 s after click at 357,712">

17. 👁 watched, 7.2 s after click at 357,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.2 s after click at 357,712">

18. 👁 watched, 8.2 s after click at 357,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 8.2 s after click at 357,712">

19. 👁 watched, 9.2 s after click at 357,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 9.2 s after click at 357,712">

20. 👁 watched, let 1 min pass<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, let 1 min pass">

**The screen it ended on**, after: click at 357,712

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
