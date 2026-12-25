# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food on the sheet nudged back 10 minutes, Home reads "Awake" with "11m · 7:08 AM", the same time as the feed ("7:08 AM · Food"). The sleep button reads "Start sleep", and Today shows "10m" sleep, from the 6:58 AM start to the 7:08 AM feed.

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

- a running sleep started 20 minutes ago (Fri 25 Dec 06:58, with the time at 07:18)
- a food feed nudged back 10 minutes, at 7:08 AM

**Steps** (11)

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

6. 👁 watched, click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 124,348<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 124,348">

9. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,576">

10. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,576">

11. 👁 watched, 3.1 s after click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 159,576">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
