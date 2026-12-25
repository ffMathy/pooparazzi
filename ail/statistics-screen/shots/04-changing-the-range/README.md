# StatisticsScreen · changing the range

✅ **Holds.** The range menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…". After tapping Last 7 days, the range read "Last 7 days", spoken with 18 December to 24 December and "3 of 7 days logged". With All days chosen, it is now spoken "All days, 22 December to 24 December": the first counted day and yesterday, with no days-logged count.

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
- Feeds at 8:00 AM and Bottles at 11:00 AM on each of the last four days (21 to 24 December)
- Diapers at 9:00 AM on each of the four days: pee + poop four and two days ago, pee only on the other two
- Sleeps from 12:00 PM to 1:30 PM on each of the four days

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 247,27">

5. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 247,27">

6. 👁 watched, click at 87,79<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 87,79">

7. 👁 watched, 1.1 s after click at 87,79<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 87,79">

8. 👁 watched, click at 105,125<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 105,125">

9. 👁 watched, 1.1 s after click at 105,125<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 105,125">

10. 👁 watched, click at 82,79<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 82,79">

11. 👁 watched, 1.1 s after click at 82,79<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 82,79">

12. 👁 watched, click at 93,242<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 93,242">

13. 👁 watched, 1.1 s after click at 93,242<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 93,242">

14. 👁 watched, 2.1 s after click at 93,242<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 93,242">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="changing the range: the final screen">
