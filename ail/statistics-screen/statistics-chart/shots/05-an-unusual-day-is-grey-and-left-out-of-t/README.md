# StatisticsChart · an unusual day is grey and left out of the average

✅ **Holds.** Now is Mon 21 Dec. With yesterday's bar pressed, the readout under the chart reads "Sun 20 Dec · 5h 30m · Unusual". The Sleep card reads "1h 30m". The chart shows the "Unusual day" legend and the note "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average." The spoken line includes "1 day unlike the others is left out of the average."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an unusual day is grey and left out of the average
Given sleeps from 12:00 PM to 1:30 PM on each of the last five days, and another from 3:00 PM to 7:00 PM yesterday
When the parent opens Sleep
Then Sleep reads "1h 30m"
And the chart shows "Unusual day" and "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."
And it is spoken with "1 day unlike the others is left out of the average."
And pressing yesterday's bar reads yesterday's short date, "· 5h 30m · Unusual"
```

**Test data**

- typed “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…”
- sleeps from 12:00 to 13:30 on each of the last five days (Wed 16 to Sun 20 Dec), plus a sleep from 15:00 to 19:00 yesterday (Sun 20 Dec), on a fresh US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 640,525">

5. after: click at 364,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,711">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 160,471<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,471">

9. after: click at 285,570<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 285,570">

10. after: scroll down at 160,500<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 160,500">

**The screen it ended on**, after: click at 285,390

<img src="final.png" width="512" alt="an unusual day is grey and left out of the average: the final screen">
