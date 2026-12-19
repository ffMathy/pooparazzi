# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food, Home reads "Awake · 10m · 2:26 PM", which is the feed's time (Last fed 2:26 PM · Food), and the sleep button reads "Start sleep". Today shows sleep "11m" for a sleep from 2:15 to the feed at 2:26. The scenario allows 11m when the minute turned: it went from 2:35 to 2:36 before the Feed sheet opened.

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

- a sleep started at 2:15 PM (20 minutes before, set with the start nudges), then a Food feed nudged back 10 minutes to 2:26 PM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 383,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 383,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,592">

7. after: click at 266,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 266,592">

8. after: click at 266,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 266,592">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

10. after: click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 85,553">

11. after: click at 124,449<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 124,449">

12. after: click at 264,393<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 264,393">

13. after: click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,553">

14. after: click at 124,347<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 124,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
