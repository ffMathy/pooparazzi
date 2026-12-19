# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food, Home reads "Awake · 10m · 1:28 PM", which is the feed's time (Last fed 1:28 PM · Food). The sleep button reads "Start sleep". Today shows "10m" sleep, from the start at 1:18 to the feed at 1:28.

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

- a sleep started on a fresh US install and nudged back 20 minutes to 1:18 PM (now 1:38 PM)
- a feed (Food) nudged back 10 minutes to 1:28 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 53,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,591">

7. after: click at 195,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 124,347<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 124,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
