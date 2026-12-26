# StatisticsChart · an unusual day is grey and left out of the average

✅ **Holds.** Sleep reads "1h 30m". The chart shows "Unusual day" and the note "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average.", and yesterday's bar is grey. The TalkBack list, scrolled earlier, included "1 day unlike the others is left out of the average." Pressing yesterday's bar shows "Fri 25 Dec · 5h 30m · Unusual".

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
- sleeps from 12:00 PM to 1:30 PM on each of the last five days (Mon 21 to Fri 25 December)
- one more sleep from 3:00 PM to 7:00 PM yesterday (Fri 25 December)

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5d 12:00 to 5d 13:30; sleep 4d 12…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 160,471<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,471">

9. after: scroll down at 640,130<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 640,130">

10. after: scroll up at 640,130<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 640,130">

11. after: scroll down at 160,560<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 160,560">

**The screen it ended on**, after: click at 285,385

<img src="final.png" width="512" alt="an unusual day is grey and left out of the average: the final screen">
