# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food with the sheet nudged back 10 minutes to 4:44 PM, Home reads "Last fed 10m, 4:44 PM · Food" and "Awake 10m · 4:44 PM", so the sleep ended at the feed's time. The sleep button reads "Start sleep", and Today shows 1 feed and "11m" sleep, the clock minutes from the 4:33 PM start to the 4:44 PM feed (the minute turned in between, which the scenario allows).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving the feed ends the sleep
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 10 minutes
When the parent taps Food
Then the sleep has ended at the feed's time: Home reads "Awake" since then, and the sleep button "Start sleep"
And Today counts the sleep from its start to the feed in clock minutes ("10m", or "11m" when the minute turned between the start and the feed)
```

**Test data**

- a running sleep started 20 minutes ago, at 4:33 PM (log 'sleep 20m to now' on a new US phone)
- a Food feed nudged back 10 minutes, to 4:44 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, 10.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 10.1 s after click at 359,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 86,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,553">

9. after: click at 124,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 124,348">

10. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,576">

11. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,576">

12. 👁 watched, 3.1 s after click at 159,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 159,576">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
