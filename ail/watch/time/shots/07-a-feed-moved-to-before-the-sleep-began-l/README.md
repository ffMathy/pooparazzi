# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** With a sleep since 11:39 AM and a food feed logged at 11:44 AM (Logged read "Food at 11:44 AM" and "Woke up too"), tapping its time, −5m twice and Done brought Logged back reading "Food at 11:34 AM", with "Woke up too" gone. Once Logged had closed, Main's title reads "Asleep 6m" at 11:45, the clock minutes since the 11:39 AM start (the minute had turned since the log at 11:44, when it was 5m), and the sleep edge button reads "Woke up".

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

- a sleep started on the watch at 11:39 AM, still running
- a food feed logged on the watch at 11:44 AM, moved back to 11:34 AM

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 952,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 952,712">

6. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 952,712">

7. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 952,712">

8. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 952,712">

9. 👁 watched, click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 952,712">

10. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 952,712">

11. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 952,712">

12. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 952,712">

13. 👁 watched, click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 840,712">

14. after: click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 952,712">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: wait 15 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 15 s">

17. after: wait 15 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 15 s">

18. after: wait 15 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 15 s">

19. after: click at 227,270<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,270">

20. after: click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 840,712">

21. after: click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 952,712">

22. after: click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 952,712">

23. after: click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 952,712">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 952,712">

26. after: click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 952,712">

27. after: click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 840,712">

28. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 840,712">

29. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 840,712">

30. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 840,712">

31. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.1 s after click at 840,712">

32. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.1 s after click at 840,712">

33. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 6.1 s after click at 840,712">

34. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 7.1 s after click at 840,712">

35. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
