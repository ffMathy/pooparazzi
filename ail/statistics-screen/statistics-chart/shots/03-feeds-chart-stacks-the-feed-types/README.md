# StatisticsChart · Feeds' chart stacks the feed types

✅ **Holds.** After opening Statistics and tapping Feeds, the row read "3.3", the legend read "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0", and the screen reader list spoke "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day." Pressing yesterday's bar now shows "Sat 26 Dec · 4" (now is Sun 27 Dec), with the legend "Breast 1", "Bottle 1", "Food 1" and "Just the time 1", and the bar is stacked in four parts.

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
- Breast feeds at 7:00 AM on each of the last four days (23 to 26 Dec)
- Bottle feeds at 11:00 AM on each of the last four days
- Feeds with Just the time at 3:00 PM on each of the last four days
- Food at 6:00 PM yesterday (Sat 26 Dec)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,444">

3. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 357,712">

4. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 357,712">

5. 👁 watched, click at 956,453<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 956,453">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,452<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,452">

8. 👁 watched, 4.2 s after click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.2 s after click at 357,712">

9. 👁 watched, click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 247,27">

10. after: click at 357,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 357,712">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: click at 160,156<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,156">

13. after: scroll down at 640,120<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 640,120">

**The screen it ended on**, after: click at 285,300

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
