# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping "Woke up" within two seconds of the start turned the edge button to "Already" over "asleep", spoken "Already asleep", while the title still read "Asleep &lt;1m". The button now reads "Woke up" again, with the title "Asleep 2m" and the state "Asleep since 2:47 AM", so the same sleep kept running. On the harness's step clock the guard still showed right after 2 s were passed and cleared three 0.3 s steps later, so its exact two-second length was only confirmed roughly.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 2:47 AM, its Logged closed with a tap on the background, still running
- an earlier sleep started at 2:46 AM and cancelled, from a first attempt that was too slow
- a sleep left over from an earlier scenario, ended before setting up

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. after: click at 60,260<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 60,260">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 60,260<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 60,260">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,490">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,490">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 60,260<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 60,260">

19. after: click at 60,260<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 60,260">

20. after: wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1 s">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
