# StatisticsChart · Feeds' chart stacks the feed types

✅ **Holds.** Feeds reads "3.3". Before the press the legend read "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0". The chart is spoken with "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day." After pressing yesterday's bar the readout is "Fri 25 Dec · 4" and the legend reads "Breast 1", "Bottle 1", "Food 1" and "Just the time 1", with the bar stacked in four shades.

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
- Breast feeds at 7:00 AM on each of the last four days (22 to 25 Dec)
- Bottle feeds at 11:00 AM on each of the last four days (22 to 25 Dec)
- Feeds with Just the time at 3:00 PM on each of the last four days (22 to 25 Dec)
- Food at 6:00 PM yesterday (Fri 25 Dec)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,489">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 957,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,497<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,497">

7. 👁 watched, click at 247,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,26">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 160,156<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,156">

10. 👁 watched, 0.6 s after click at 285,300<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 285,300">

11. 👁 watched, 1.1 s after click at 285,300<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 285,300">

12. 👁 watched, 1.6 s after click at 285,300<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 285,300">

**The screen it ended on**, after: click at 285,300

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
