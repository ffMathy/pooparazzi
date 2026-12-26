# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Diaper at 1:10 AM" (10 minutes before 1:20) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 5m" (asleep since 1:15 AM, clock 1:20), the sleep edge button reads "Woke up", and the Diaper row reads "10m".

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

- a new watch with no earlier logs, its clock set to 0.85 s a step
- a sleep started at 1:20 AM and moved back to 1:15 AM, so it started 5 minutes ago
- a plain diaper change logged at 1:20 AM during that sleep, with Logged reading "Woke up too", then moved to 1:10 AM

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: scroll down at 228,400<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 228,400">

4. after: click at 228,508<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 228,508">

5. after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

6. after: click at 228,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,376">

7. after: click at 228,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 228,500">

8. after: click at 228,360<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,360">

9. after: click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 75,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 228,478<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 228,478">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 572,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 572,712">

14. after: click at 841,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 841,712">

15. after: click at 228,494<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 228,494">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 228,382<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 228,382">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: wait 0.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 0.5 s">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

25. after: wait 0.5 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.5 s">

26. after: wait 0.5 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 0.5 s">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. after: click at 228,360<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 228,360">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. after: wait 0.5 s<br>
   <img src="step-30.png" width="512" alt="step 30: after: wait 0.5 s">

31. after: wait 0.5 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 0.5 s">

32. after: click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 950,712">

33. after: click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 950,712">

34. after: click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 950,712">

35. after: click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
