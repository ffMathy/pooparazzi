# StatisticsChart · the open row's chart

✅ **Holds.** Poop's chart shows the scale "2", the dates "21 Nov" and "20 Dec", and "Last 30 days". Its legend reads "Poop only 1.3" and "Pee + poop 0.0". TalkBack reads "Poop per day, 21 November to 20 December. Highest 2 on Sunday 20 December. Lowest 1 on Saturday 19 December. Days before 18 December are left out. Poop only 1.3 a day. Pee + poop 0.0 a day." Today is Mon 21 Dec, so yesterday is 20 Dec and two days ago is 19 Dec. The first counted day is 18 Dec, because the first day of logging (17 Dec) is left out.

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
- poop diapers at 9:00 AM on Thu 17, Fri 18, Sat 19 and Sun 20 Dec, plus one at 1:00 PM on Sun 20 Dec, on a fresh US install (now Mon 21 Dec 07:28)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 3d 09:00; poop 2d 0…” at 640,526">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

**The screen it ended on**, after: click at 246,26

<img src="final.png" width="512" alt="the open row's chart: the final screen">
