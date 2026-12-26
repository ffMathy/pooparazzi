# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** Tapping Woke up a few seconds after the start (past the two seconds) showed Logged "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with Undo and no time to change. An earlier sleep that crossed the minute's turn read "Slept 1m". Turning the crown while Logged was visibly open opened nothing: Logged stayed and its ring ran on. Now that Logged has closed, Main's sleep edge button reads "Start sleep", and the screen reader list says only "Start sleep · button", with no state.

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

- a watch reset with New watch, with no feeds, diapers or sleeps
- a first sleep started 11:10 AM and cancelled within the minute ("Slept &lt;1m")
- a second sleep started 11:10 AM and cancelled after the minute turned to 11:11 ("Slept 1m")
- a third sleep started 11:11 AM with the clock stepped at 0.85 s, cancelled about 6 seconds in ("Slept &lt;1m"), with the crown turned on its open Logged

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. 👁 watched, 0.6 s after click at 340,230<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 340,230">

5. 👁 watched, 1.1 s after click at 340,230<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 340,230">

6. 👁 watched, 1.6 s after click at 340,230<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 340,230">

7. 👁 watched, 2.1 s after click at 340,230<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 340,230">

8. 👁 watched, 2.6 s after click at 340,230<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 340,230">

9. after: click at 340,230<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 340,230">

10. after: click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 75,712">

11. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,490">

12. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,490">

13. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,490">

14. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,490">

15. after: click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,490">

16. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,494">

17. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 227,494">

18. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 227,494">

19. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,494">

20. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 227,494">

21. 👁 watched, click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 227,490">

22. after: click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,494">

23. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after scroll down at 227,345">

24. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after scroll down at 227,345">

25. 👁 watched, 3.1 s after scroll down at 227,345<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after scroll down at 227,345">

26. 👁 watched, 4.1 s after scroll down at 227,345<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after scroll down at 227,345">

27. 👁 watched, 5.1 s after scroll down at 227,345<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 5.1 s after scroll down at 227,345">

28. 👁 watched, 6.1 s after scroll down at 227,345<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.1 s after scroll down at 227,345">

29. 👁 watched, click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 841,712">

30. after: scroll down at 227,345<br>
   <img src="step-30.png" width="512" alt="step 30: after: scroll down at 227,345">

31. after: click at 227,494<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,494">

32. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after wait 1 s">

33. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after wait 1 s">

34. 👁 watched, click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 952,712">

35. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 952,712">

36. 👁 watched, click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 952,712">

37. after: wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: after: wait 1 s">

38. after: click at 952,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 952,712">

39. after: click at 952,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 952,712">

40. after: click at 952,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 952,712">

41. after: click at 952,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 952,712">

42. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after scroll down at 227,345">

43. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after scroll down at 227,345">

44. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after scroll down at 227,345">

45. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after scroll down at 227,345">

46. after: scroll down at 227,345<br>
   <img src="step-46.png" width="512" alt="step 46: after: scroll down at 227,345">

**The screen it ended on**, after: click at 952,712

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
