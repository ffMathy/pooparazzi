# HistoryScreen · a sleep across midnight is listed on both days

✅ **Holds.** Yesterday ("Yesterday · Sat 19 Dec") listed "Sleep · 4h 00m" over "Fri 10:00 PM – 2:00 AM" and counted "2h 00m" sleep. Two days ago is headed "Fri 18 Dec" alone, lists "Sleep · 4h 00m" over "10:00 PM – 2:00 AM" with no weekday, and counts "2h 00m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep across midnight is listed on both days
Given a sleep from 10:00 PM two days ago to 2:00 AM yesterday
Then yesterday lists "Sleep · 4h 00m" over the start's short weekday, "10:00 PM – 2:00 AM", and counts "2h 00m" sleep
And two days ago, headed by its short date alone, lists "10:00 PM – 2:00 AM" and counts "2h 00m" sleep
```

**Test data**

- typed “sleep 2d 22:00 to 1d 02:00”
- a new US install with one sleep logged from Fri 18 Dec 10:00 PM to Sat 19 Dec 2:00 AM (now Sun 20 Dec)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2d 22:00 to 1d 02:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2d 22:00 to 1d 02:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 2d 22:00 to 1d 02:00” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2d 22:00 to 1d 02:00” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 36,78<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 36,78">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a sleep across midnight is listed on both days: the final screen">
