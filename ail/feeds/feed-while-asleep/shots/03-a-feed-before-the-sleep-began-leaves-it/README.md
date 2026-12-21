# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged to 6:22 PM (before the 6:25 PM sleep start), the feed was saved: Last fed reads "26m · 6:22 PM" and Today shows 1 feed. The sleep kept running: the Lamp reads "Asleep" with "6:25 PM", its start, and the sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep logged with "sleep 20m to now", started 6:25 PM and still running
- a feed (just the time) logged at 6:22 PM through the Feed sheet nudged back 25 minutes

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 195,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 195,347">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,449<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,449">

5. after: click at 52,442<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,442">

6. after: click at 124,442<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 124,442">

7. after: click at 265,417<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 265,417">

8. after: click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 85,553">

9. after: click at 52,415<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,415">

10. after: click at 265,393<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 265,393">

11. after: click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 85,553">

12. after: click at 52,347<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 52,347">

13. after: click at 124,347<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 124,347">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
