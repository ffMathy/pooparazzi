# StatisticsChart · the open row's chart

✅ **Holds.** Poop's open chart shows the scale "2", the dates "26 Nov" and "25 Dec", and the range's name "Last 30 days" by the dashed line. Its legend reads "Poop only 1.3" and "Pee + poop 0.0". It is spoken "Poop per day, 26 November to 25 December. Highest 2 on Friday 25 December. Lowest 1 on Thursday 24 December. Days before 23 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Today is Sat 26 Dec, so 25 Dec is yesterday and 24 Dec is two days ago. 23 Dec is the first counted day: the app says "3 of 30 days logged" and draws bars for 23, 24 and 25 Dec only.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the open row's chart
Given poop diapers at 9:00 AM on each of the last four days, and one more at 1:00 PM yesterday
When the parent opens Statistics
Then Poop's chart reads its scale "2", the range's first and last dates, and the range's name
And its legend reads "Poop only 1.3" and "Pee + poop 0.0"
And it is spoken "Poop per day," the range's dates, "Highest 2 on" yesterday, "Lowest 1 on" two days ago, "Days before" the first counted day "are left out.", then "Poop only 1.3 a day. Pee + poop 0.0 a day."
```

**Test data**

- typed “poop 4d 09:00; poop 3d 09:00; poop 2d 0…”
- a fresh US install with poop diapers at 9:00 AM on 22, 23, 24 and 25 Dec
- one more poop diaper at 1:00 PM on Fri 25 Dec (yesterday)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 620,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 620,497">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 620,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 620,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="the open row's chart: the final screen">
