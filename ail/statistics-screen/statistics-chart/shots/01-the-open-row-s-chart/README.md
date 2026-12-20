# StatisticsChart · the open row's chart

✅ **Holds.** Poop's chart shows the scale "2", the dates "20 Nov" and "19 Dec", and the range name "Last 30 days". Its legend reads "Poop only 1.3" and "Pee + poop 0.0". It is spoken as "Poop per day, 20 November to 19 December. Highest 2 on Saturday 19 December. Lowest 1 on Friday 18 December. Days before 17 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Now is Sun 20 Dec, so that is yesterday, two days ago, and the first counted day after the first logged day (16 Dec).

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
- a new US install with poops at 9:00 on 16, 17, 18 and 19 Dec and one at 13:00 on 19 Dec (now Sun 20 Dec)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,525">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the open row's chart: the final screen">
