# StatisticsScreen · changing the range

✅ **Holds.** Tapping the range opened a menu offering Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…". After choosing Last 7 days, the range read "Last 7 days", spoken "Last 7 days, 18 December to 24 December, 3 of 7 days logged". After choosing All days, it is spoken "All days, 22 December to 24 December": the first counted day (21 December, the first logged day, is left out) and yesterday (today is 25 December), with no days-logged count.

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

- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- on each of the last four days (21 to 24 December): a feed at 8:00, a bottle at 11:00, a pee diaper at 9:00 (with poop too four and two days ago) and a sleep from 12:00 to 13:30

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,496">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 247,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 247,27">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 0.6 s after click at 87,78<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 87,78">

9. 👁 watched, 1.1 s after click at 87,78<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 87,78">

10. 👁 watched, click at 105,125<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 105,125">

11. 👁 watched, 0.6 s after click at 105,125<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 105,125">

12. 👁 watched, 1.1 s after click at 105,125<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 105,125">

13. 👁 watched, click at 82,78<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 82,78">

14. 👁 watched, 0.6 s after click at 82,78<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 82,78">

15. 👁 watched, 1.1 s after click at 82,78<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 82,78">

16. 👁 watched, click at 93,242<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 93,242">

17. 👁 watched, 0.6 s after click at 93,242<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 93,242">

18. 👁 watched, 1.1 s after click at 93,242<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 93,242">

19. 👁 watched, 1.6 s after click at 93,242<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 93,242">

**The screen it ended on**, after: click at 87,78

<img src="final.png" width="512" alt="changing the range: the final screen">
