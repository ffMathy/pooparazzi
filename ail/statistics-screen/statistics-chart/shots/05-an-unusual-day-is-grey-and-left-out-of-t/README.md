# StatisticsChart · an unusual day is grey and left out of the average

✅ **Holds.** Sleep reads "1h 30m". The chart shows the "Unusual day" legend and the note "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average.", and yesterday's bar is grey. The TalkBack summary, read earlier in its list, includes "1 day unlike the others is left out of the average." Pressing yesterday's bar reads "Thu 24 Dec · 5h 30m · Unusual".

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
- sleeps from 12:00 PM to 1:30 PM on each of 20, 21, 22, 23 and 24 December (the last five days; today is Fri 25 Dec)
- a second sleep from 3:00 PM to 7:00 PM on 24 December (yesterday)

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 36,78<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 36,78">

9. after: click at 36,78<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 36,78">

10. after: click at 36,78<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 36,78">

11. after: click at 36,78<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 36,78">

12. after: click at 36,78<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 36,78">

13. after: click at 264,27<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 264,27">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

15. after: click at 166,471<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 166,471">

16. after: scroll down at 650,130<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll down at 650,130">

17. after: scroll up at 650,130<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll up at 650,130">

18. after: scroll down at 160,350<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 160,350">

**The screen it ended on**, after: click at 285,280

<img src="final.png" width="512" alt="an unusual day is grey and left out of the average: the final screen">
