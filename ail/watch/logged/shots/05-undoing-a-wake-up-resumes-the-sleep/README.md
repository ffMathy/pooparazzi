# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After one tap on Undo on the wake-up's Logged, Main shows the sleep running again: the title read "Asleep 11m" right after (start 2:37 PM, ended at 2:48 PM) and now reads "Asleep 14m", matching the 2:51 PM the watch face showed, and the sleep edge button reads "Woke up". Outside this scenario: Main's own clock text stayed at 2:49 while the watch face showed 2:51.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 2:47 PM, its start moved 10 minutes back to 2:37 PM on Time
- that sleep ended with Woke up at 2:48 PM (Slept 11m), then taken back with Undo

**Steps** (51)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 825,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 825,712">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,508">

8. after: click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 825,712">

9. after: click at 227,250<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,250">

10. after: click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,480">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,508">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,508">

15. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,508">

16. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,508">

17. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,508">

18. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,508">

19. 👁 watched, click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 825,712">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after wait 1 s">

22. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after wait 1 s">

23. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after wait 1 s">

24. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after wait 1 s">

25. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after wait 1 s">

26. 👁 watched, click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 825,712">

27. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 825,712">

30. 👁 watched, click at 694,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 694,712">

31. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 694,712">

32. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 694,712">

33. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.1 s after click at 694,712">

34. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after click at 694,712">

35. 👁 watched, click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 825,712">

36. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 825,712">

37. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 825,712">

38. 👁 watched, click at 694,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 694,712">

39. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 694,712">

40. 👁 watched, wait 5 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, wait 5 s">

41. 👁 watched, 2.1 s after wait 5 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after wait 5 s">

42. 👁 watched, 4.1 s after wait 5 s<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after wait 5 s">

43. 👁 watched, 6.1 s after wait 5 s<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 6.1 s after wait 5 s">

44. 👁 watched, 8.1 s after wait 5 s<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 8.1 s after wait 5 s">

45. 👁 watched, wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 1 s">

46. 👁 watched, wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, wait 1 s">

47. 👁 watched, click at 226,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 226,712">

48. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 226,712">

49. 👁 watched, click at 226,516<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 226,516">

50. 👁 watched, 1.1 s after click at 226,516<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 226,516">

51. 👁 watched, 2.1 s after click at 226,516<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 226,516">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
