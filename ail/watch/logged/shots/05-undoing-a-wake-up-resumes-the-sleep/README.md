# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the wake-up's Logged, Undone showed and then Main came back with the sleep running again: the title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 11:55 PM", at 12:05) and the sleep edge button reads "Woke up" with 10m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 12:05 AM, its start moved back 10 minutes to 11:55 PM on Time
- that sleep ended with Woke up at 12:05 AM (slept 10m), then taken back with Undo

**Steps** (44)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,494">

3. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,494">

4. 👁 watched, click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,382">

5. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,382">

6. 👁 watched, click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 227,382">

7. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,382">

8. 👁 watched, wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, wait 1 s">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 155,324">

11. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 155,324">

12. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, wait 1 s">

18. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after wait 1 s">

19. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after wait 1 s">

20. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after wait 1 s">

21. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after wait 1 s">

22. 👁 watched, click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, click at 227,250<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 227,250">

25. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,250">

26. 👁 watched, click at 227,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 227,480">

27. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,480">

28. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,480">

29. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,480">

30. 👁 watched, click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, click at 227,510<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 227,510">

33. 👁 watched, 0.6 s after click at 227,510<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,510">

34. 👁 watched, 1.1 s after click at 227,510<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,510">

35. 👁 watched, 1.6 s after click at 227,510<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,510">

36. 👁 watched, 2.1 s after click at 227,510<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,510">

37. 👁 watched, 2.6 s after click at 227,510<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 227,510">

38. 👁 watched, 3.1 s after click at 227,510<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 227,510">

39. 👁 watched, 3.6 s after click at 227,510<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.6 s after click at 227,510">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 950,712">

42. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 950,712">

43. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 950,712">

44. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
