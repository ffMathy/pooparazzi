# StatisticsChart · the open row's chart

✅ **Holds.** Poop's chart shows the scale "2", the dates "27 Nov" and "26 Dec" and the range's name "Last 30 days". Its legend reads "Poop only 1.3" and "Pee + poop 0.0". The screen reader list reads "Poop per day, 27 November to 26 December. Highest 2 on Saturday 26 December. Lowest 1 on Friday 25 December. Days before 24 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Today is Sun 27 Dec, so yesterday is 26 Dec and two days ago is 25 Dec. The first counted day is 24 Dec, because the app leaves out the first day of logging (23 Dec).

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
- Poop diapers at 9:00 AM on Wed 23, Thu 24, Fri 25 and Sat 26 December (the last four days; today is Sun 27 December)
- One more poop diaper at 1:00 PM on Sat 26 December (yesterday)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 630,444">

3. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 357,712">

4. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 357,712">

5. 👁 watched, wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, wait 1.5 s">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: scroll down at 640,120<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,120">

**The screen it ended on**, after: scroll up at 640,120

<img src="final.png" width="512" alt="the open row's chart: the final screen">
