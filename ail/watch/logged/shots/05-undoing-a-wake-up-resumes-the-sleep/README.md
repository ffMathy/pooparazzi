# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After Undo on Logged ("Woke up at 8:51 PM", slept 10m), Undone showed and then Main shows the sleep running again: the title reads "Asleep 13m", spoken "since 8:41 PM", which matches the clock at 8:54 (the original start is kept; 3 minutes passed while the test clock was stepped). The sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 8:51 PM, its start moved back to 8:41 PM on Time so it was 10 minutes old
- that sleep ended with Woke up at 8:51 PM, then taken back with Undo

**Steps** (44)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: drag from 900,712 to 560,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 900,712 to 560,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,494">

8. after: click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,382">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. after: click at 227,215<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,215">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

15. 👁 watched, 0.6 s after hover over at 716,300<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after hover over at 716,300">

16. 👁 watched, 1.1 s after hover over at 716,300<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after hover over at 716,300">

17. 👁 watched, 1.5 s after hover over at 716,300<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.5 s after hover over at 716,300">

18. 👁 watched, 2 s after hover over at 716,300<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2 s after hover over at 716,300">

19. 👁 watched, 2.5 s after hover over at 716,300<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.5 s after hover over at 716,300">

20. 👁 watched, 3 s after hover over at 716,300<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3 s after hover over at 716,300">

21. 👁 watched, 3.5 s after hover over at 716,300<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.5 s after hover over at 716,300">

22. 👁 watched, click at 716,300<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 716,300">

23. 👁 watched, 0.6 s after click at 716,300<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 716,300">

24. 👁 watched, 1 s after click at 716,300<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1 s after click at 716,300">

25. 👁 watched, 1.5 s after click at 716,300<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.5 s after click at 716,300">

26. 👁 watched, 2 s after click at 716,300<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2 s after click at 716,300">

27. 👁 watched, 2.5 s after click at 716,300<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.5 s after click at 716,300">

28. 👁 watched, click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 840,712">

29. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 840,712">

30. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 840,712">

31. 👁 watched, 1.5 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.5 s after click at 840,712">

32. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 840,712">

33. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after click at 840,712">

34. 👁 watched, 3 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3 s after click at 840,712">

35. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.6 s after click at 840,712">

36. 👁 watched, click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 840,712">

37. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 840,712">

38. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 840,712">

39. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 840,712">

40. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 840,712">

41. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.6 s after click at 840,712">

42. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 840,712">

43. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.6 s after click at 840,712">

44. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.1 s after click at 840,712">

**The screen it ended on**, after: hover over at 716,300

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
