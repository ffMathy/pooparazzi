# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food with the feed nudged back to 7:59 PM, the sleep's own start minute, Home shows the sleep button "Start sleep" and no "Awake" row. The Lamp reads "Last fed" 21 m at 7:59 PM · Food. Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep, as with nothing slept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a fresh install (New: US) with onboarding skipped
- a sleep started and nudged back to 7:59 PM (20 minutes before)
- a Food feed whose sheet opened seconds after, nudged −15m and −5m to 7:59 PM

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 52,591<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,591">

4. after: click at 52,592<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,592">

5. after: click at 196,592<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 196,592">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

7. after: click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,429">

8. after: click at 288,22<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,22">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. after: click at 52,592<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,592">

11. after: click at 196,592<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 196,592">

12. after: click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,647">

13. after: click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,553">

14. after: click at 52,347<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 52,347">

15. after: click at 196,347<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 196,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
