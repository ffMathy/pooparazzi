# WatchLogged · undo takes a watch log back

✅ **Holds.** Tapping Undo on Logged after its first second showed Undone reading "Undone". With the clock stepped at 0.85 s, Undone was still up after one step and Main was back by the second (about 1.7 s, the first step past a second and a half), its Feed row reading "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undo takes a watch log back
Given Logged for a food feed, after its first second
When the parent taps Undo
Then Undone reads "Undone"
And a second and a half later Main is back, the Feed row reading "No feeds yet"
```

**Test data**

- a food feed logged on a freshly reset watch at about 6:48, then undone
- the watch's clock held at 0.85 s a step to get past Logged's first second and to time Undone

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,484">

5. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.4 s after click at 227,508">

14. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.7 s after click at 227,508">

15. 👁 watched, 1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1 s after click at 227,508">

16. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 227,508">

17. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 227,508">

18. 👁 watched, 1.9 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.9 s after click at 227,508">

19. 👁 watched, 2.2 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.2 s after click at 227,508">

20. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.5 s after click at 227,508">

21. 👁 watched, 2.8 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.8 s after click at 227,508">

22. 👁 watched, click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 227,508">

23. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.4 s after click at 227,508">

24. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.7 s after click at 227,508">

25. 👁 watched, 1 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1 s after click at 227,508">

26. 👁 watched, 1.2 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.2 s after click at 227,508">

27. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,508">

28. 👁 watched, 1.9 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.9 s after click at 227,508">

29. 👁 watched, 2.2 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after click at 227,508">

30. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after click at 227,508">

31. 👁 watched, 2.8 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.8 s after click at 227,508">

32. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 227,508">

33. 👁 watched, 3.4 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.4 s after click at 227,508">

34. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.7 s after click at 227,508">

35. 👁 watched, click at 227,440<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 227,440">

36. 👁 watched, 0.4 s after click at 227,440<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.4 s after click at 227,440">

37. 👁 watched, 0.7 s after click at 227,440<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after click at 227,440">

38. 👁 watched, 1 s after click at 227,440<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1 s after click at 227,440">

39. 👁 watched, 1.3 s after click at 227,440<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.3 s after click at 227,440">

40. 👁 watched, 1.6 s after click at 227,440<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 227,440">

41. 👁 watched, 1.9 s after click at 227,440<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.9 s after click at 227,440">

42. 👁 watched, 2.2 s after click at 227,440<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.2 s after click at 227,440">

43. 👁 watched, 2.5 s after click at 227,440<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.5 s after click at 227,440">

44. 👁 watched, 2.8 s after click at 227,440<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.8 s after click at 227,440">

45. 👁 watched, 3.1 s after click at 227,440<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.1 s after click at 227,440">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
