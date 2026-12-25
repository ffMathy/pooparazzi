# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food with the feed nudged back 20 minutes to 7:01 PM (the sleep's own start minute), the sleep button reads "Start sleep", Home shows only "Last fed 20m, 7:01 PM · Food" with no "Awake" row, and Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep, as with nothing slept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago (Fri 25 Dec 19:01), logged on a fresh US install
- a Food feed opened seconds later at 7:21 PM and nudged back 20 minutes (-10m twice) to 7:01 PM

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

6. 👁 watched, click at 86,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 86,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 124,348<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 124,348">

9. after: click at 124,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 124,348">

10. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,576">

11. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,576">

12. 👁 watched, 3.1 s after click at 159,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 159,576">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
