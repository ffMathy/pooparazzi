# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After New: US with 'sleep 20m to now' (sleep from 6:32 PM), I opened the Feed sheet seconds later, nudged back 20 minutes with −15m and −5m so it read 6:32 PM, and tapped Food. Home now reads Last fed 6:32 PM · Food. The sleep button reads "Start sleep". Home and the TalkBack list show no "Awake" row. Today shows 1 feed and sleep "&lt;1m", as with nothing slept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a fresh US install with a sleep started 20 minutes ago (6:32 PM, still running), then a Food feed nudged back to 6:32 PM

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 787,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,712">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 52,449<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,449">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 52,442<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,442">

10. after: click at 195,442<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 195,442">

11. after: scroll down at 640,150<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 640,150">

12. after: scroll up at 640,120<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll up at 640,120">

13. after: scroll down at 640,150<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 640,150">

14. after: click at 47,386<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 47,386">

15. after: click at 175,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 175,712">

16. after: click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 85,553">

17. after: click at 364,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 364,712">

18. after: click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 85,553">

19. after: click at 52,347<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 52,347">

20. after: click at 195,347<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 195,347">

21. after: click at 158,575<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 158,575">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
