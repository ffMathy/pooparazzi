# StatisticsChart · the open row's chart

✅ **Holds.** Poop's chart shows the scale "2", the dates "24 Nov" and "23 Dec", and "Last 30 days"; its legend reads "Poop only 1.3" and "Pee + poop 0.0". It is spoken "Poop per day, 24 November to 23 December. Highest 2 on Wednesday 23 December. Lowest 1 on Tuesday 22 December. Days before 21 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Today is Thu 24 Dec, so those are yesterday and two days ago, and 21 December is the first of the 3 counted days.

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
- poop diapers at 9:00 AM on 20, 21, 22 and 23 December (the last four days)
- one more poop diaper at 1:00 PM on 23 December (yesterday)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,497">

5. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.7 s after click at 359,712">

6. 👁 watched, click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 247,27">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the open row's chart: the final screen">
