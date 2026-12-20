# StatisticsChart · Feeds' chart stacks the feed types

✅ **Holds.** Feeds reads "3.3". The spoken summary on the right reads "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day." After the deselect in step 9, the legend read Breast 1.0, Bottle 1.0, Food 0.3 and Just the time 1.0. Pressing yesterday's bar (Sat 19 Dec; now is Sun 20 Dec) puts "Sat 19 Dec · 4" in place of the dates, and the legend reads "Breast 1", "Bottle 1", "Food 1", "Just the time 1".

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
- a fresh US install with feeds on Wed 16 to Sat 19 Dec: breast 07:00, bottle 11:00 and feed with just the time 15:00 each day, plus food 18:00 on Sat 19 Dec

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,519">

3. after: click at 363,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,711">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,527<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “breast 4d 07:00; bottle 4d 11:00; feed …” at 640,527">

6. after: click at 363,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,711">

7. after: click at 246,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 246,27">

8. after: click at 150,156<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 150,156">

9. after: click at 285,300<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 285,300">

10. after: click at 285,300<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 285,300">

**The screen it ended on**, after: click at 285,300

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
