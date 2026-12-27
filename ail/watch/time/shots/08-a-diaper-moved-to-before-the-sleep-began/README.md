# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done at 12:07, Logged read "Diaper at 11:57 PM" (10 minutes earlier) and "Woke up too" was gone. Once Logged had closed, Main's title reads "Asleep 8m" at 12:10, which is the time since the unchanged 12:02 AM start (it was 5m at 12:07; the clock moved on while Logged was closing). The sleep edge button reads "Woke up", and the Diaper row gives the last diaper at 11:57 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a plain diaper change logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Diaper at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a running sleep with its start moved to 12:02 AM, 5 minutes before the watch's 12:07
- a plain diaper change logged at 12:07 AM with neither Pee nor Poop checked, then moved back to 11:57 PM
- the test clock held in steps while logging, then returned to real time so Logged could close

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: scroll down at 228,400<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 228,400">

4. after: click at 228,508<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 228,508">

5. after: click at 228,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,376">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 228,336<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 228,336">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 1 s">

17. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 840,712">

18. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 840,712">

19. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 840,712">

20. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 840,712">

21. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 840,712">

22. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 840,712">

23. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 840,712">

24. 👁 watched, click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 840,712">

25. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 840,712">

28. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 840,712">

29. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after click at 840,712">

30. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.1 s after click at 840,712">

31. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 7.1 s after click at 840,712">

32. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
