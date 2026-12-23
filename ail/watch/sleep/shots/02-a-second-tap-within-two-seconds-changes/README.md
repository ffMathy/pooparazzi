# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up about 1 s after the start, once Logged was closed with a background tap, made the button read "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". After about 2 s of stepped clock (six steps of 0.3 s) the button reads "Woke up" again, and the sleep still runs: title "Asleep &lt;1m", state "Asleep since 10:08 PM".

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

- a new watch with no feeds or diapers, its clock set to 0.3 s a step
- a sleep started at 10:08 PM, its Logged closed with a tap on the background about 1 s after the start

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 90,270<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 90,270">

6. after: click at 825,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 825,712">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. after: click at 90,270<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 90,270">

11. 👁 watched, 0.3 s after click at 340,250<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.3 s after click at 340,250">

12. 👁 watched, 0.5 s after click at 340,250<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.5 s after click at 340,250">

13. 👁 watched, 0.7 s after click at 340,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after click at 340,250">

14. after: click at 340,250<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 340,250">

15. 👁 watched, 0.3 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.3 s after click at 227,480">

16. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 227,480">

17. 👁 watched, 0.8 s after click at 227,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.8 s after click at 227,480">

18. 👁 watched, click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 572,712">

19. after: click at 227,480<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,480">

20. after: click at 695,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 695,712">

21. after: wait 0.3 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 0.3 s">

22. after: wait 0.3 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 0.3 s">

23. 👁 watched, 0.3 s after click at 340,250<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.3 s after click at 340,250">

24. 👁 watched, 0.5 s after click at 340,250<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.5 s after click at 340,250">

25. 👁 watched, 0.7 s after click at 340,250<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.7 s after click at 340,250">

26. after: click at 340,250<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 340,250">

27. 👁 watched, 0.3 s after click at 227,480<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.3 s after click at 227,480">

28. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,480">

29. 👁 watched, 0.8 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.8 s after click at 227,480">

30. 👁 watched, click at 695,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 695,712">

31. after: click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,480">

32. after: click at 572,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 572,712">

33. after: click at 695,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 695,712">

34. after: click at 695,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 695,712">

35. after: wait 0.3 s<br>
   <img src="step-35.png" width="512" alt="step 35: after: wait 0.3 s">

36. after: click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 825,712">

37. after: click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 825,712">

38. 👁 watched, 0.3 s after click at 340,250<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.3 s after click at 340,250">

39. 👁 watched, 0.5 s after click at 340,250<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.5 s after click at 340,250">

40. 👁 watched, click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,480">

41. 👁 watched, 0.3 s after click at 227,480<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.3 s after click at 227,480">

42. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,480">

43. 👁 watched, 0.8 s after click at 227,480<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.8 s after click at 227,480">

44. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,480">

45. after: click at 340,250<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 340,250">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
