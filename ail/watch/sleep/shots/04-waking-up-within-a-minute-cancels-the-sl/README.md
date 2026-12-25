# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** After tapping Woke up a few seconds into the sleep (past two seconds, Logged closed), Logged read "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with an Undo button and no time to change. Turning the crown while Logged was open opened nothing; Logged stayed. Once Logged closed, Main's sleep edge button reads "Start sleep", and the screen reader list says only "Start sleep · button" with no "Awake since" state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up within a minute cancels the sleep on the watch
Given a sleep started a few seconds ago, past the two seconds, its Logged closed
When the parent taps Woke up
Then Logged reads "Sleep cancelled" over how long it lasted in clock minutes: "Slept <1m", spoken "Slept less than a minute", or "Slept 1m" when it crossed a minute's turn (4:20:50 to 4:21:10), with Undo and no time to change
And turning the crown there opens nothing
And once Logged has closed, the sleep edge button reads "Start sleep" with no state, as no sleep is left
```

**Test data**

- a new watch with no feeds, diapers or sleeps
- a sleep started at 3:16 PM and cancelled within a minute (first try, where the crown turn came too late)
- a sleep started at 3:17 PM with the clock at 0.85 s a step, its Logged stepped until it closed, then ended with Woke up within the minute

**Steps** (59)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.4 s after click at 227,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 227,480">

8. 👁 watched, 0.7 s after click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 227,480">

9. after: click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,480">

10. 👁 watched, 0.4 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.4 s after scroll down at 227,345">

11. 👁 watched, 0.7 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after scroll down at 227,345">

12. 👁 watched, 1 s after scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1 s after scroll down at 227,345">

13. 👁 watched, 1.3 s after scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.3 s after scroll down at 227,345">

14. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after scroll down at 227,345">

15. 👁 watched, 1.9 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.9 s after scroll down at 227,345">

16. 👁 watched, 2.2 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.2 s after scroll down at 227,345">

17. 👁 watched, 2.5 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.5 s after scroll down at 227,345">

18. 👁 watched, 2.8 s after scroll down at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.8 s after scroll down at 227,345">

19. 👁 watched, click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 840,712">

20. after: scroll down at 227,345<br>
   <img src="step-20.png" width="512" alt="step 20: after: scroll down at 227,345">

21. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.5 s after click at 227,494">

22. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 227,494">

23. after: click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,494">

24. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after wait 1 s">

25. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after wait 1 s">

26. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after wait 1 s">

27. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after wait 1 s">

28. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after wait 1 s">

29. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after wait 1 s">

30. 👁 watched, 3.6 s after wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.6 s after wait 1 s">

31. 👁 watched, click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 950,712">

32. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 950,712">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 950,712">

35. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 950,712">

36. after: wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 1 s">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 950,712">

39. after: click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 950,712">

40. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 950,712">

41. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 950,712">

42. after: click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. after: click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 950,712">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, click at 227,480<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 227,480">

48. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 227,480">

49. 👁 watched, scroll down at 227,345<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, scroll down at 227,345">

50. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after scroll down at 227,345">

51. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after scroll down at 227,345">

52. 👁 watched, click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 950,712">

53. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 950,712">

54. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 950,712">

55. after: click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 950,712">

56. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 950,712">

57. 👁 watched, click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 950,712">

58. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 950,712">

59. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
