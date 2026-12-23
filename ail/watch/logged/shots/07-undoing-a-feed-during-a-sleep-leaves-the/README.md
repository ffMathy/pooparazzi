# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on the food feed's Logged ("Food at 2:53 PM" over "Woke up too") and then Undone, Main shows the sleep still running: the title reads "Asleep 9m" (since 2:47 PM, matching the 2:56 PM the watch face showed just before), the sleep edge button reads "Woke up" and the Feed row reads "No feeds yet". Right after the Undo, with the clock in stepped mode, the title read "Asleep 6m". Not judged, as the scenario doesn't mention it: Main's own clock text still reads 2:54, behind the face's 2:56, since the stepped clock was used.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a running sleep, started on the watch at 2:52 PM and moved back 5 minutes to 2:47 PM, so Main read "Asleep 6m" when the feed was logged
- a food feed logged at 2:53 PM during that sleep, then taken back with Undo

**Steps** (56)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,494">

7. after: click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,494">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. 👁 watched, 0.6 s after click at 227,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,191">

10. 👁 watched, 1.1 s after click at 227,191<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,191">

11. 👁 watched, 1.6 s after click at 227,191<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,191">

12. 👁 watched, click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 825,712">

13. after: click at 227,191<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,191">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, click at 227,271<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,271">

18. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,271">

19. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,271">

20. 👁 watched, click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,484">

21. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.5 s after click at 227,484">

22. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 227,484">

23. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after click at 227,484">

24. 👁 watched, click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 825,712">

25. after: click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,508">

26. 👁 watched, 0.8 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.8 s after click at 227,508">

27. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,508">

28. 👁 watched, 2.3 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.3 s after click at 227,508">

29. 👁 watched, click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 825,712">

30. 👁 watched, 0.9 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.9 s after click at 825,712">

31. 👁 watched, 1.7 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.7 s after click at 825,712">

32. 👁 watched, click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 825,712">

33. 👁 watched, 0.9 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.9 s after click at 825,712">

34. 👁 watched, 1.7 s after click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.7 s after click at 825,712">

35. 👁 watched, click at 695,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 695,712">

36. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 695,712">

37. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 695,712">

38. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 695,712">

39. 👁 watched, click at 695,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 695,712">

40. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 695,712">

41. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 695,712">

42. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 695,712">

43. 👁 watched, wait 1 s<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, wait 1 s">

44. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 5.1 s after wait 1 s">

45. 👁 watched, wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 1 s">

46. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.6 s after wait 1 s">

47. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 5.1 s after wait 1 s">

48. 👁 watched, 7.6 s after wait 1 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 7.6 s after wait 1 s">

49. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

50. 👁 watched, click at 225,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 225,712">

51. 👁 watched, 1.1 s after click at 225,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 225,712">

52. 👁 watched, 2.1 s after click at 225,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 225,712">

53. 👁 watched, click at 227,517<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 227,517">

54. 👁 watched, 1.1 s after click at 227,517<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 227,517">

55. 👁 watched, 2.1 s after click at 227,517<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 227,517">

56. 👁 watched, 3.1 s after click at 227,517<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 3.1 s after click at 227,517">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
