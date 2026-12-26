# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 1:06 AM" (10 minutes before 1:16) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 7m", which matches the sleep's unchanged start at 1:11 AM with the clock now at 1:18 (it was 5m when the feed was logged), and the sleep edge button reads "Woke up". The Feed row reads 12m, at 1:06 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a running sleep started on the watch, its start moved to 1:11 AM, 5 minutes before the feed was logged
- a food feed logged at 1:16 AM during that sleep, moved back 10 minutes to 1:06 AM

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,480">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,508">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 245,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 245,191">

11. after: scroll down at 227,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,400">

12. after: wait 0.9 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.9 s">

13. after: wait 0.9 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.9 s">

14. after: wait 0.9 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.9 s">

15. after: click at 227,360<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,360">

16. after: wait 0.9 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.9 s">

17. after: wait 0.9 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 0.9 s">

18. after: wait 0.9 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 0.9 s">

19. after: click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 840,712">

20. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 840,712">

21. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 840,712">

22. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 840,712">

23. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 840,712">

24. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 840,712">

25. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 6.1 s after click at 840,712">

26. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 7.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
