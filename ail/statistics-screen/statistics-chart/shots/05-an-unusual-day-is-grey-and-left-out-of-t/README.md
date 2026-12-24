# StatisticsChart · an unusual day is grey and left out of the average

✅ **Holds.** Sleep reads "1h 30m"; the chart shows a grey last bar, the legend "Unusual day" and the note "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."; the TalkBack list, scrolled down earlier, included "1 day unlike the others is left out of the average."; pressing yesterday's bar reads "Wed 23 Dec · 5h 30m · Unusual".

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
- sleeps from 12:00 PM to 1:30 PM on each of the last five days (19 to 23 December)
- a sleep from 3:00 PM to 7:00 PM yesterday (Wed 23 December)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…”">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: wait 2 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 2 s">

10. after: click at 156,471<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 156,471">

11. after: scroll down at 640,130<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 640,130">

12. after: scroll up at 640,130<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll up at 640,130">

13. after: scroll down at 156,500<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 156,500">

**The screen it ended on**, after: click at 285,365

<img src="final.png" width="512" alt="an unusual day is grey and left out of the average: the final screen">
