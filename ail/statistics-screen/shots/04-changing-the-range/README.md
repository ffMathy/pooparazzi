# StatisticsScreen · changing the range

✅ **Holds.** The range menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…". After tapping Last 7 days the range read "Last 7 days", spoken "Last 7 days, 20 December to 26 December, 3 of 7 days logged". After choosing All days it is spoken "All days, 24 December to 26 December": the first counted day (23 December, the first logged day, is left out) to yesterday (now is 27 December), with no days-logged count.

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
- Phone clock: Sun 27 Dec 18:30, new install (US)
- On each of the last four days (23 to 26 December): a feed at 8:00 AM, a bottle at 11:00 AM, a pee diaper at 9:00 AM (with poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,451">

3. 👁 watched, 3.2 s after click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 356,712">

4. 👁 watched, 6.2 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 356,712">

5. 👁 watched, click at 956,453<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 956,453">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,451<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,451">

8. 👁 watched, 4.2 s after click at 356,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.2 s after click at 356,712">

9. 👁 watched, click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 247,27">

10. after: click at 356,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 356,712">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. 👁 watched, 0.6 s after click at 87,78<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 87,78">

13. 👁 watched, 1.1 s after click at 87,78<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 87,78">

14. 👁 watched, click at 105,124<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 105,124">

15. 👁 watched, 0.6 s after click at 105,124<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 105,124">

16. 👁 watched, 1.1 s after click at 105,124<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 105,124">

17. 👁 watched, click at 82,78<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 82,78">

18. 👁 watched, 0.6 s after click at 82,78<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 82,78">

19. 👁 watched, 1.1 s after click at 82,78<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 82,78">

20. 👁 watched, click at 93,242<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 93,242">

21. 👁 watched, 0.6 s after click at 93,242<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 93,242">

22. 👁 watched, 1.1 s after click at 93,242<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 93,242">

23. 👁 watched, 1.6 s after click at 93,242<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 93,242">

**The screen it ended on**, after: click at 87,78

<img src="final.png" width="512" alt="changing the range: the final screen">
