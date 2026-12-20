# StatisticsChart · Feeds' chart stacks the feed types

✅ **Holds.** All four Thens hold, the last one on an earlier screen. On the screen now, after reopening Statistics and tapping Feeds, Feeds reads "3.3". The legend reads "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0". The spoken line for the chart includes "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day." Earlier (step 8), pressing yesterday's bar (19 Dec) showed "Sat 19 Dec · 4" and the legend "Breast 1", "Bottle 1", "Food 1", "Just the time 1". Outside this scenario: pressing the same bar again (steps 9–14) did not take the readout away, which the bar-pressing scenario checks.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feeds' chart stacks the feed types
Given on each of the last four days a Breast feed at 7:00 AM, a Bottle at 11:00 AM and a feed with Just the time at 3:00 PM, and Food at 6:00 PM yesterday
When the parent opens Statistics, then taps Feeds
Then Feeds reads "3.3"
And the legend reads "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0"
And it is spoken with "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day."
And pressing yesterday's bar reads yesterday's short date, "· 4", and the legend "Breast 1", "Bottle 1", "Food 1" and "Just the time 1"
```

**Test data**

- typed “breast 4d 07:00; bottle 4d 11:00; feed …”
- a fresh US install with feeds logged on each of the last four days (16–19 Dec): Breast at 07:00, Bottle at 11:00 and Just the time at 15:00, plus Food at 18:00 yesterday (19 Dec)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,518<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,518">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,526">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 247,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 247,26">

8. after: click at 150,156<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 150,156">

9. after: click at 285,295<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 285,295">

10. after: scroll down at 150,500<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 150,500">

11. after: scroll up at 150,450<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll up at 150,450">

12. after: click at 26,26<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 26,26">

13. after: click at 247,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 247,26">

**The screen it ended on**, after: click at 150,156

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
