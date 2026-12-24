# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 12:54 AM" (10 minutes before the 1:04 AM feed) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 5m" (since 12:59 AM, at 1:04) and the sleep edge button reads "Woke up".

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

- typed “sleep 5m to now”
- a sleep running since 12:59 AM, 5 minutes before now, started from the phone's Logs box with "sleep 5m to now" and New
- a food feed logged on the watch at 1:04 AM, reading "Woke up too", then moved to 12:54 AM

**Steps** (56)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 840,712">

4. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 840,712">

5. 👁 watched, click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 840,712">

6. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 840,712">

7. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 840,712">

8. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,270">

11. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,270">

12. 👁 watched, click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,484">

13. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.5 s after click at 227,484">

14. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.9 s after click at 227,484">

15. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 227,484">

16. after: click at 227,270<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,270">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: click at 494,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 494,712">

19. after: type “sleep 5m to now” at 640,496<br>
   <img src="step-19.png" width="512" alt="step 19: after: type “sleep 5m to now” at 640,496">

20. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.6 s after click at 359,712">

21. 👁 watched, click at 912,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 912,712">

22. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 912,712">

23. 👁 watched, click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 840,712">

24. after: click at 359,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 359,712">

25. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,270">

26. 👁 watched, click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 227,484">

27. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 227,484">

28. 👁 watched, click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 950,712">

29. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.7 s after click at 950,712">

30. 👁 watched, click at 250,360<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 250,360">

31. 👁 watched, 0.7 s after click at 250,360<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.7 s after click at 250,360">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.8 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.8 s after click at 950,712">

34. 👁 watched, click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 155,324">

35. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 155,324">

36. 👁 watched, click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 155,324">

37. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 155,324">

38. 👁 watched, click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,508">

39. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 227,508">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 950,712">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. after: click at 227,270<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,270">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 950,712">

48. after: click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 950,712">

49. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 950,712">

50. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 950,712">

51. after: click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 950,712">

52. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 950,712">

53. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 950,712">

54. after: click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 950,712">

55. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 950,712">

56. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
