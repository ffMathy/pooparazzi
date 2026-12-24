# TodayGrid · Today counts what was logged today

✅ **Holds.** Today reads "1 feed", "1 pee", "1 poop" and "20m sleep", matching the running sleep's clock (Asleep 20m since 8:39 PM, now 8:59 PM), and the screen reader list says "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today counts what was logged today
Given a feed logged now with Just the time, a diaper with Pee and Poop logged now, then a sleep that started 20 minutes ago and still runs
Then Today reads "1" "feed", "1" "pee", "1" "poop" and the running sleep's clock minutes ("20m")
And it is spoken "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep"
```

**Test data**

- typed “feed now; pee+poop now; sleep 20m to now”
- a feed logged now (8:59 PM) with just the time
- a diaper with pee and poop logged now (8:59 PM)
- a sleep started 20 minutes ago (8:39 PM), still running

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now; pee+poop now; sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now; pee+poop now; sleep 20m to now” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 359,712">

8. 👁 watched, 1.2 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 359,712">

9. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 359,712">

10. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.2 s after click at 359,712">

11. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 359,712">

12. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 359,712">

13. 👁 watched, click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 359,712">

14. 👁 watched, 1.1 s after click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 359,712">

15. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 359,712">

16. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 359,712">

17. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 359,712">

18. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after click at 359,712">

19. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 6.1 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Today counts what was logged today: the final screen">
