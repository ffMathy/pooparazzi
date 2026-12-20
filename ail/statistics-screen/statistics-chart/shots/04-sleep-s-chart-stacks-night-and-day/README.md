# StatisticsChart · Sleep's chart stacks night and day

✅ **Holds.** Statistics is open with the Sleep row selected; it reads "3h 30m", and the chart's legend reads "By night 2h 00m" and "By day 1h 30m". TalkBack says the same: "By night 2 hours a day. By day 1 hour 30 minutes a day."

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
- a new US install with sleeps from 12:00 to 13:30 and from 21:00 to 23:00 on each of the last four days (16–19 Dec)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 21…” at 640,526">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 246,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 246,27">

**The screen it ended on**, after: click at 150,471

<img src="final.png" width="512" alt="Sleep's chart stacks night and day: the final screen">
