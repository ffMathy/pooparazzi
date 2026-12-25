# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Diaper at 9:22 AM" (10 minutes before 9:32) and "Woke up too" was gone. Once Logged closed, Main's title read "Asleep 7m", now "Asleep 8m", since the unchanged 9:27 start, and the sleep edge button reads "Woke up". It was past 5m because I held the clock and then let it run before Logged closed. Outside this scenario: the clock at the top still shows 9:32, while the sleep and diaper counts both put the time at 9:35; this may come from holding the test clock.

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

- a running sleep, its start set to 9:27 AM, 5 minutes before the 9:32 clock
- a plain diaper change logged at 9:32 AM during that sleep, then moved to 9:22 AM

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: scroll down at 228,400<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 228,400">

4. after: click at 228,508<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 228,508">

5. 👁 watched, 0.6 s after click at 228,376<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 228,376">

6. 👁 watched, 1.1 s after click at 228,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 228,376">

7. 👁 watched, click at 228,496<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 228,496">

8. 👁 watched, 0.6 s after click at 228,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 228,496">

9. 👁 watched, 1.1 s after click at 228,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 228,496">

10. 👁 watched, 1.6 s after click at 228,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 228,496">

11. after: click at 228,376<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 228,376">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. after: wait 2 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 2 s">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, click at 494,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 494,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 359,712">

19. after: click at 912,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 912,712">

20. after: click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 840,712">

21. after: wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1 s">

22. after: wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 1 s">

23. after: wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 1 s">

24. after: wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 1 s">

25. after: wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 1 s">

26. after: wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 1 s">

27. after: wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1 s">

28. after: wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1 s">

29. after: wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 1 s">

30. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 228,508">

31. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 228,508">

32. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 228,508">

33. 👁 watched, wait 6 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, wait 6 s">

34. 👁 watched, 1.1 s after wait 6 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after wait 6 s">

35. 👁 watched, 2.1 s after wait 6 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after wait 6 s">

36. 👁 watched, click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 840,712">

37. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 840,712">

38. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 840,712">

39. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 840,712">

40. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.1 s after click at 840,712">

41. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 5.1 s after click at 840,712">

42. 👁 watched, click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 840,712">

43. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 840,712">

44. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 840,712">

45. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.1 s after click at 840,712">

46. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.1 s after click at 840,712">

47. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 5.1 s after click at 840,712">

48. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 6.1 s after click at 840,712">

49. 👁 watched, wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
