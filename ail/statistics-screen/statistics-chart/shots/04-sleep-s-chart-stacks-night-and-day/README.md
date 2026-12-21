# StatisticsChart · Sleep's chart stacks night and day

✅ **Holds.** After opening Statistics and tapping Sleep, the Sleep row reads "3h 30m" and its chart legend reads "By night 2h 00m" and "By day 1h 30m". The app logged only the sleeps 12:00–13:30 and 21:00–23:00 on each of 17–20 Dec (now Mon 21 Dec).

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
- on each of the last four days (Thu 17 to Sun 20 Dec), a sleep from 12:00 to 13:30 and another from 21:00 to 23:00, on a fresh US install

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,527<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,527">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 247,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 247,26">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

**The screen it ended on**, after: click at 70,470

<img src="final.png" width="512" alt="Sleep's chart stacks night and day: the final screen">
