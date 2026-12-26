# StatisticsScreen · changing the range

✅ **Holds.** The range menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…". After tapping Last 7 days the chip read "Last 7 days", spoken "19 December to 25 December, 3 of 7 days logged". With All days chosen it is spoken "All days, 23 December to 25 December": the first counted day (22 December, the first logged day, is left out) to yesterday (now is 26 December), with no days-logged count.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing the range
Given the same four days
When the parent taps the range, then Last 7 days
Then the menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…"
And the range reads "Last 7 days", spoken with its first and last day and "3 of 7 days logged"
And All days is spoken with the first counted day and yesterday, and no days-logged count
```

**Test data**

- typed “feed 4d 08:00; pee+poop 4d 09:00; bottl…”
- on each of the last four days (22 to 25 December): a feed at 8:00 AM, a bottle at 11:00 AM and a sleep from 12:00 PM to 1:30 PM
- a pee diaper at 9:00 AM on each of those days, with poop too four and two days ago (22 and 24 December)

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. 👁 watched, 0.6 s after click at 87,78<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 87,78">

11. 👁 watched, 1.1 s after click at 87,78<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 87,78">

12. 👁 watched, click at 105,124<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 105,124">

13. 👁 watched, 0.6 s after click at 105,124<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 105,124">

14. 👁 watched, 1.1 s after click at 105,124<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 105,124">

15. 👁 watched, click at 82,78<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 82,78">

16. 👁 watched, 0.6 s after click at 82,78<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 82,78">

17. 👁 watched, 1.1 s after click at 82,78<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 82,78">

18. 👁 watched, click at 93,242<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 93,242">

19. 👁 watched, 0.6 s after click at 93,242<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 93,242">

20. 👁 watched, 1.1 s after click at 93,242<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 93,242">

21. 👁 watched, 1.6 s after click at 93,242<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 93,242">

**The screen it ended on**, after: click at 87,78

<img src="final.png" width="512" alt="changing the range: the final screen">
