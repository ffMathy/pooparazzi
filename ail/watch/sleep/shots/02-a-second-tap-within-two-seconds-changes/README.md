# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of Start sleep (after closing Logged with a tap on the background) made the button read "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". Once the two seconds had passed, the button reads "Woke up" again, with the state "Asleep since 8:59 AM", and the title still reads "Asleep &lt;1m", so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 8:59 AM, still running, its Logged closed with a tap on the background
- earlier sleeps from setting up, ended within a minute and so cancelled
- the harness clock slowed to 0.3 s a step for the second tap, then set back to real time

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: click at 60,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 60,300">

8. 👁 watched, 0.5 s after wait 0.1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.5 s after wait 0.1 s">

9. 👁 watched, 0.9 s after wait 0.1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after wait 0.1 s">

10. 👁 watched, 1.3 s after wait 0.1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.3 s after wait 0.1 s">

11. 👁 watched, 1.7 s after wait 0.1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.7 s after wait 0.1 s">

12. 👁 watched, 2.1 s after wait 0.1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after wait 0.1 s">

13. 👁 watched, 2.5 s after wait 0.1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.5 s after wait 0.1 s">

14. 👁 watched, 2.9 s after wait 0.1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.9 s after wait 0.1 s">

15. 👁 watched, 3.3 s after wait 0.1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.3 s after wait 0.1 s">

16. 👁 watched, 3.7 s after wait 0.1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.7 s after wait 0.1 s">

17. 👁 watched, click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 840,712">

18. after: wait 0.1 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 0.1 s">

19. after: click at 60,300<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 60,300">

20. after: click at 60,300<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 60,300">

21. after: click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,490">

22. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after wait 1 s">

23. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after wait 1 s">

24. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after wait 1 s">

25. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after wait 1 s">

26. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.6 s after wait 1 s">

27. 👁 watched, click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 840,712">

28. after: wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1 s">

29. after: click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 840,712">

30. after: click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 840,712">

31. after: click at 227,490<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,490">

32. after: click at 60,300<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 60,300">

33. after: click at 60,300<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 60,300">

34. after: click at 60,300<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 60,300">

35. after: click at 227,480<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,480">

36. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 840,712">

37. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 840,712">

38. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 840,712">

39. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 840,712">

40. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 840,712">

41. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 840,712">

42. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.6 s after click at 840,712">

43. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
