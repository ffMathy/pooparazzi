# StatisticsScreen · changing the range

✅ **Holds.** The menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…" (step 8). After choosing Last 7 days the chip read "Last 7 days", spoken "13 December to 19 December, 3 of 7 days logged" (step 9). Now, with All days chosen, the screen reader reads "All days, 17 December to 19 December · button". 17 December is the first counted day: logging began on 16 December, and that first day is left out. 19 December is yesterday, since now is Sun 20 Dec. There is no days-logged count.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing the range
Given the same four days
When the parent taps the range, then Last 7 days
Then the menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…"
And the range reads "Last 7 days", spoken with its first and last day and "3 of 7 days logged"
And All days is spoken with the first counted day and yesterday, and no days-logged count
```

**Test data**

- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- New: US install with four days logged (16–19 Dec): feed 08:00, bottle 11:00, pee 09:00 (pee+poop 4d and 2d ago), sleep 12:00–13:30 each day

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,527<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,527">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 246,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 246,27">

8. after: click at 86,78<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,78">

9. after: click at 105,124<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 105,124">

10. after: click at 82,78<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 82,78">

**The screen it ended on**, after: click at 93,242

<img src="final.png" width="512" alt="changing the range: the final screen">
