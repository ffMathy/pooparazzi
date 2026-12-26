# WatchSleep · waking up on the watch

✅ **Holds.** With the clock at 8:03 PM and a sleep running since 7:53 PM, one tap on Woke up opened Logged reading "Woke up at 8:03 PM" over "Slept 10m", spoken "Slept 10 minutes", with Undo. Once Logged had closed, the sleep edge button reads "Start sleep", and the screen reader line says "Start sleep · Awake since 8:03 PM · button", the time of the tap. The watch now shows 8:07 (and "4m" awake) only because the app's clock was switched from stepped to real time after the tap so that Logged could close.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up on the watch
Given a sleep that started 10 minutes ago
When the parent taps Woke up
Then Logged reads "Woke up at" the time now over "Slept 10m", spoken "Slept 10 minutes", with Undo
And once Logged has closed, the sleep edge button reads "Start sleep", in the state "Awake since" the time now
```

**Test data**

- a running sleep whose start was moved back 10 minutes in Time, from 8:03 PM to 7:53 PM, then ended at 8:03 PM with Woke up

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 155,324">

5. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 155,324">

6. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 155,324">

7. 👁 watched, click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 155,324">

8. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 155,324">

9. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 155,324">

10. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 155,324">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 228,508">

13. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 228,508">

14. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 228,508">

15. 👁 watched, click at 228,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 228,480">

16. 👁 watched, 0.6 s after click at 228,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 228,480">

17. 👁 watched, 1.1 s after click at 228,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 228,480">

18. 👁 watched, 1.6 s after click at 228,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 228,480">

19. 👁 watched, 2.1 s after click at 228,480<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 228,480">

20. 👁 watched, 2.6 s after click at 228,480<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.6 s after click at 228,480">

21. 👁 watched, 3.1 s after click at 228,480<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 228,480">

22. 👁 watched, 3.6 s after click at 228,480<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.6 s after click at 228,480">

23. 👁 watched, 4.1 s after click at 228,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 228,480">

24. 👁 watched, 4.6 s after click at 228,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.6 s after click at 228,480">

25. 👁 watched, 5.1 s after click at 228,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 5.1 s after click at 228,480">

26. 👁 watched, 5.6 s after click at 228,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.6 s after click at 228,480">

27. 👁 watched, 6.1 s after click at 228,480<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 228,480">

28. 👁 watched, 6.6 s after click at 228,480<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.6 s after click at 228,480">

29. 👁 watched, 7.1 s after click at 228,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 7.1 s after click at 228,480">

30. 👁 watched, 7.6 s after click at 228,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.6 s after click at 228,480">

31. 👁 watched, click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 950,712">

32. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 950,712">

33. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 950,712">

34. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 950,712">

35. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 950,712">

36. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 950,712">

37. 👁 watched, click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 840,712">

38. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 840,712">

39. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 840,712">

40. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 840,712">

41. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 840,712">

42. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.6 s after click at 840,712">

43. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 840,712">

44. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.6 s after click at 840,712">

45. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 4.1 s after click at 840,712">

46. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.6 s after click at 840,712">

47. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 5.1 s after click at 840,712">

48. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 5.6 s after click at 840,712">

49. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 6.1 s after click at 840,712">

50. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 6.6 s after click at 840,712">

51. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 7.1 s after click at 840,712">

52. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 7.6 s after click at 840,712">

53. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
