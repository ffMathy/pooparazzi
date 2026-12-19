# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food on the Feed sheet nudged back 10 minutes, Home reads "Awake" with "10m · 8:07 PM", which is since the feed's time (Last fed 8:07 PM · Food). The sleep button reads "Start sleep". Today shows "11m" sleep, the clock minutes from the sleep's start at 7:56 PM to the feed at 8:07 PM. The top bar's "Couldn't save" comes from the test phone, not the app.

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

- a sleep started at 8:16 PM and backdated to 7:56 PM, then a Food feed at 8:07 PM (nudged −10m) that ended it

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,592">

7. after: click at 196,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 124,449<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 124,449">

11. after: click at 264,393<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 264,393">

12. after: click at 26,26<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 26,26">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. after: click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 85,553">

15. after: click at 124,348<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 124,348">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
