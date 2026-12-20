# StatisticsChart · the open row's chart

✅ **Holds.** Poop's chart shows the scale "2", the dates "20 Nov" and "19 Dec", and the range name "Last 30 days". Its legend reads "Poop only 1.3" and "Pee + poop 0.0". The screen reader reads "Poop per day, 20 November to 19 December. Highest 2 on Saturday 19 December. Lowest 1 on Friday 18 December. Days before 17 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Today is Sun 20 Dec, so yesterday is 19 Dec, two days ago is 18 Dec, and 17 Dec is the first counted day because the first day of logging (16 Dec) is left out.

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
- poop diapers at 09:00 on Wed 16, Thu 17, Fri 18 and Sat 19 Dec, and one at 13:00 on Sat 19 Dec, on a new US install (now Sun 20 Dec)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 246,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 246,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the open row's chart: the final screen">
