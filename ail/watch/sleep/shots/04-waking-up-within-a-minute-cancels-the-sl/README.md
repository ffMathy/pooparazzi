# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** Tapping Woke up a few seconds after the start (past two seconds, Logged closed) showed Logged with "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with Undo and no time to change. Turning the crown there, also with its buttons enabled, opened nothing. Now that Logged has closed, the sleep edge button reads "Start sleep" and the screen reader reads only "Start sleep · button", with no "Awake since" state.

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

- a new watch with no feeds, diapers or sleeps (New watch)
- a sleep started on the watch and cancelled within a minute by Woke up, done twice: once in real time, once with the clock at 0.85 s a step to turn the crown while Logged was open

**Steps** (45)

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

6. 👁 watched, 0.6 s after click at 95,265<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 95,265">

7. 👁 watched, 1.1 s after click at 95,265<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 95,265">

8. 👁 watched, 1.6 s after click at 95,265<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 95,265">

9. after: click at 95,265<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 95,265">

10. after: click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 75,712">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,494">

13. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,494">

14. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,494">

15. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 227,494">

16. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 227,494">

17. 👁 watched, click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,494">

18. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,494">

19. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,494">

20. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,494">

21. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,494">

22. after: click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,494">

23. after: click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 840,712">

24. after: wait 0.3 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 0.3 s">

25. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,150">

26. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,150">

27. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,150">

28. 👁 watched, 2.1 s after click at 227,150<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,150">

29. 👁 watched, 2.6 s after click at 227,150<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 227,150">

30. 👁 watched, wait 0.3 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, wait 0.3 s">

31. after: click at 227,150<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,150">

32. after: wait 0.3 s<br>
   <img src="step-32.png" width="512" alt="step 32: after: wait 0.3 s">

33. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after scroll down at 227,345">

34. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after scroll down at 227,345">

35. 👁 watched, wait 0.3 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, wait 0.3 s">

36. after: scroll down at 227,345<br>
   <img src="step-36.png" width="512" alt="step 36: after: scroll down at 227,345">

37. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after scroll down at 227,345">

38. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after scroll down at 227,345">

39. 👁 watched, click at 227,150<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 227,150">

40. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 227,150">

41. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 227,150">

42. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 227,150">

43. 👁 watched, 2.1 s after click at 227,150<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 227,150">

44. 👁 watched, 2.6 s after click at 227,150<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.6 s after click at 227,150">

45. 👁 watched, 3.1 s after click at 227,150<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.1 s after click at 227,150">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
