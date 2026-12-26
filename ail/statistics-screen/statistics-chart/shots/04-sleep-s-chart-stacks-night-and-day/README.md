# StatisticsChart · Sleep's chart stacks night and day

✅ **Holds.** After opening Statistics and tapping Sleep, the Sleep row is open and reads "3h 30m"; its legend reads "By night 2h 00m" and "By day 1h 30m", with each bar stacked in two colours. The header says "3 of 30 days logged" and three bars show for the four days given, which the scenario's Then lines do not mention.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Sleep's chart stacks night and day
Given on each of the last four days a sleep from 12:00 PM to 1:30 PM and another from 9:00 PM to 11:00 PM
When the parent opens Statistics, then taps Sleep
Then Sleep reads "3h 30m"
And the legend reads "By night 2h 00m" and "By day 1h 30m"
```

**Test data**

- typed “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…”
- Sleeps from 12:00 PM to 1:30 PM on each of the last four days (22-25 Dec)
- Sleeps from 9:00 PM to 11:00 PM on each of the last four days (22-25 Dec)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 956,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,497">

5. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…”<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…”">

6. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.7 s after click at 359,712">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: wait 2 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 2 s">

**The screen it ended on**, after: click at 160,471

<img src="final.png" width="512" alt="Sleep's chart stacks night and day: the final screen">
