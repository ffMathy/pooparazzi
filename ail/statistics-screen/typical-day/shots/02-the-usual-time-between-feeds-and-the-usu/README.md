# TypicalDay · the usual time between feeds and the usual sleep

✅ **Holds.** The Typical day card reads "Last 30 days", "By day" and "By night". Between feeds shows "3h 00m" over "3h 00m–3h 00m" by day and "–" by night. Sleep shows "1h 30m" over "1h 30m–1h 30m" by day and "–" by night. Between diapers and Awake show "–" in both columns. The TalkBack list reads "Between feeds. By day: about 3 hours, usually 3 hours to 3 hours. By night: not logged."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the usual time between feeds and the usual sleep
Given on each of the last four days a feed at 8:00 AM and at 11:00 AM, and a sleep from 12:00 PM to 1:30 PM
When the parent opens Statistics
Then "Typical day" reads "Last 30 days", "By day" and "By night"
And "Between feeds" reads "3h 00m" over "3h 00m–3h 00m" by day and "–" by night
And "Sleep" reads "1h 30m" over "1h 30m–1h 30m" by day and "–" by night, and "Between diapers" and "Awake" read "–"
And "Between feeds" is spoken "Between feeds. By day: about 3 hours, usually 3 hours to 3 hours. By night: not logged."
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; sleep 4d …”
- on each of the last four days (21 to 24 Dec): a feed at 8:00 AM and a feed at 11:00 AM
- on each of the last four days (21 to 24 Dec): a sleep from 12:00 PM to 1:30 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; sleep 4d …” at 620,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; sleep 4d …” at 620,489">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 957,497<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 957,497">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: type “feed 4d 08:00; feed 4d 11:00; sleep 4d …” at 620,497<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “feed 4d 08:00; feed 4d 11:00; sleep 4d …” at 620,497">

8. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.7 s after click at 359,712">

9. 👁 watched, click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 247,27">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. after: scroll down at 160,500<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 160,500">

**The screen it ended on**, after: scroll down at 620,120

<img src="final.png" width="512" alt="the usual time between feeds and the usual sleep: the final screen">
