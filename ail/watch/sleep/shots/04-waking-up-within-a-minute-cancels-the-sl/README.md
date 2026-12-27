# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** Tapping Woke up a few seconds after the start showed Logged with "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with an Undo button and no time to change. Turning the crown on it opened nothing, also after stepping the clock on. Once Logged closed, the sleep edge button reads "Start sleep", read by the screen reader as "Start sleep · button" with no "Asleep since" or "Awake since" state.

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

- the phone and watch reset with New: US, with no logs
- a sleep started on the watch at 11:26 PM and cancelled within a minute with Woke up
- a second sleep started on the watch at 11:27 PM with the clock stepped by hand, cancelled about 5 seconds later with Woke up

**Steps** (48)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,150">

8. after: click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,712">

9. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,494">

10. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,494">

11. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,494">

12. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,494">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 841,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 841,712">

15. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after wait 1 s">

16. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after wait 1 s">

17. 👁 watched, click at 953,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 953,712">

18. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 953,712">

19. 👁 watched, click at 953,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 953,712">

20. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 953,712">

21. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 953,712">

22. after: wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 1 s">

23. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 953,712">

24. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 953,712">

25. after: click at 953,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 953,712">

26. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 953,712">

27. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 953,712">

28. after: click at 953,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 953,712">

29. 👁 watched, 0.7 s after click at 953,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.7 s after click at 953,712">

30. 👁 watched, 1.3 s after click at 953,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.3 s after click at 953,712">

31. after: click at 953,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 953,712">

32. 👁 watched, 0.7 s after click at 953,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.7 s after click at 953,712">

33. 👁 watched, click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 227,494">

34. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 227,494">

35. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 227,494">

36. 👁 watched, scroll down at 227,345<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, scroll down at 227,345">

37. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after scroll down at 227,345">

38. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after scroll down at 227,345">

39. 👁 watched, click at 953,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 953,712">

40. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 953,712">

41. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 953,712">

42. 👁 watched, click at 953,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 953,712">

43. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 953,712">

44. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 953,712">

45. 👁 watched, click at 953,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 953,712">

46. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 953,712">

47. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 953,712">

48. 👁 watched, 1.6 s after click at 953,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 953,712">

**The screen it ended on**, after: click at 953,712

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
