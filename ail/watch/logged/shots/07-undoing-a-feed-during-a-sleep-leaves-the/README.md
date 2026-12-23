# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After tapping Undo on Logged ("Food at 10:02 PM" / "Woke up too"), Undone showed and then Main came back: the title reads "Asleep 5m" (asleep since 9:57 PM, clock 10:02), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started at 10:02 PM on a new watch, its start moved back 5 minutes to 9:57 PM on Time
- a food feed logged at 10:02 PM during that sleep, then taken back with Undo

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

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

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,191">

11. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 695,712">

12. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 695,712">

13. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 695,712">

14. 👁 watched, click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 155,324">

15. after: click at 695,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 695,712">

16. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 227,508">

17. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,508">

18. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 227,508">

19. 👁 watched, click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,271">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.5 s after click at 227,484">

22. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 227,484">

23. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after click at 227,484">

24. after: click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,484">

25. 👁 watched, 0.6 s after click at 240,510<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 240,510">

26. 👁 watched, 1.1 s after click at 240,510<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 240,510">

27. 👁 watched, 1.6 s after click at 240,510<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 240,510">

28. 👁 watched, 2.1 s after click at 240,510<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 240,510">

29. 👁 watched, 2.6 s after click at 240,510<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 240,510">

30. 👁 watched, 3.1 s after click at 240,510<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 240,510">

31. after: click at 240,510<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 240,510">

32. after: click at 572,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 572,712">

33. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,494">

34. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 227,494">

35. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 227,494">

36. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 4.1 s after click at 227,494">

37. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 5.1 s after click at 227,494">

38. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 6.1 s after click at 227,494">

39. 👁 watched, click at 228,191<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 228,191">

40. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 228,191">

41. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 228,191">

42. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 228,191">

43. after: click at 227,494<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 227,494">

44. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 155,324">

45. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 155,324">

46. after: click at 155,324<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 155,324">

47. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,508">

48. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.1 s after click at 227,508">

49. 👁 watched, click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 227,271">

50. after: click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 227,508">

51. after: click at 695,712<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 695,712">

52. after: click at 825,712<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 825,712">

53. after: click at 240,508<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 240,508">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
