# StatisticsChart · Sleep's chart stacks night and day

✅ **Holds.** After opening Statistics and tapping Sleep, the Sleep row reads "3h 30m", and the legend under its stacked bars reads "By night 2h 00m" and "By day 1h 30m".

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
- 8 sleeps: 12:00 PM to 1:30 PM and 9:00 PM to 11:00 PM on each of the last four days (19 to 22 December), on a fresh US install with nothing else logged

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 957,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 630,496">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 247,27">

9. 👁 watched, click at 160,471<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,471">

10. 👁 watched, 1.1 s after click at 160,471<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,471">

11. 👁 watched, 2.1 s after click at 160,471<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,471">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Sleep's chart stacks night and day: the final screen">
