# StatisticsChart · Feeds' chart stacks the feed types

✅ **Holds.** Feeds reads "3.3". Before the press the legend read Breast 1.0, Bottle 1.0, Food 0.3 and Just the time 1.0, and the spoken summary ends "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day." With yesterday's bar pressed, the readout is "Wed 23 Dec · 4" and the legend reads Breast 1, Bottle 1, Food 1 and Just the time 1, with the bar stacked in four shades.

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
- Breast feeds at 7:00 AM on 20, 21, 22 and 23 December
- Bottle feeds at 11:00 AM on 20, 21, 22 and 23 December
- Feeds with Just the time at 3:00 PM on 20, 21, 22 and 23 December
- a Food feed at 6:00 PM yesterday, Wednesday 23 December (the phone's today is Thursday 24 December)

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,490">

3. 👁 watched, 3.2 s after click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 358,712">

4. 👁 watched, 6.2 s after click at 358,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 358,712">

5. 👁 watched, click at 956,497<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 956,497">

6. after: click at 358,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 358,712">

7. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,497<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 630,497">

8. 👁 watched, 3.7 s after click at 358,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.7 s after click at 358,712">

9. 👁 watched, click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 247,27">

10. after: click at 358,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 358,712">

11. after: click at 160,156<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,156">

**The screen it ended on**, after: click at 285,300

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
