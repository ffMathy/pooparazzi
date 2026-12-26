# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** For a sleep started at 6:14 AM and ended at 6:25 AM, the first −5m gave "Woke up · −5m" at 6:20 AM. The second stopped at "Woke up · −9m" at 6:16 AM, not −10m, and −5m was then read as "button, disabled". After Done, Logged reads "Woke up at 6:16 AM" over "Slept 2m", which matches the clock minutes from 6:14 to 6:16. The app doesn't show seconds, so the limit was checked by the −9m offset and the minutes shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a wake-up stays a minute after the sleep's start
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent opens Time from its Logged and taps −5m twice
Then the time stops at the first whole minute at least a minute after the start, to the second: from a start at 5:42:50, a wake-up at 5:53:05 goes back to 5:44:05, "Woke up · −9m", and −5m can't be tapped any more
And Done shows Logged "Woke up at" that time over how long the baby slept in clock minutes ("Slept 2m" there, "Slept 1m" when the seconds allow)
```

**Test data**

- typed “sleep 10m to now”
- a reset from the phone with "sleep 10m to now" in the Logs box: one running sleep, started at 6:14 AM
- that sleep ended on the watch with Woke up at 6:25 AM, then moved to 6:16 AM

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,490<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,490">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 494,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 494,712">

9. after: type “sleep 10m to now” at 640,489<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “sleep 10m to now” at 640,489">

10. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 359,712">

11. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 359,712">

12. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 6.1 s after click at 359,712">

13. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 8.1 s after click at 359,712">

14. 👁 watched, click at 912,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 912,712">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. after: click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 840,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 227,360<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,360">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
