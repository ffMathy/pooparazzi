# WatchSleep · waking up on the watch

✅ **Holds.** With the sleep running since 6:28 PM and the clock at 6:38 PM, one tap on Woke up showed Logged reading "Woke up at 6:38 PM" over "Slept 10m", spoken "Slept 10 minutes", with Undo. Once Logged closed, the sleep edge button reads "Start sleep", in the state "Awake since 6:38 PM", the time of the tap (the clock has since moved on to 6:40).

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

- a sleep started on the watch at 6:38 PM, its start moved back 10 minutes to 6:28 PM on the Time screen
- that sleep ended at 6:38 PM with one tap on Woke up

**Steps** (47)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: wait 2 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 2 s">

6. after: wait 2 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 2 s">

7. after: wait 2 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 2 s">

8. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 155,324">

9. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 155,324">

10. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 155,324">

11. 👁 watched, 2.1 s after click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 155,324">

12. 👁 watched, click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,508">

13. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,508">

14. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,508">

15. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,508">

16. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,508">

17. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 227,508">

18. 👁 watched, wait 3 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, wait 3 s">

19. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after wait 3 s">

20. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after wait 3 s">

21. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after wait 3 s">

22. 👁 watched, click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 950,712">

25. 👁 watched, click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 840,712">

26. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 840,712">

27. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 840,712">

28. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 840,712">

29. 👁 watched, click at 227,250<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,250">

30. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,250">

31. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 227,250">

32. 👁 watched, 3.1 s after click at 227,250<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 227,250">

33. 👁 watched, click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 227,480">

34. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,480">

35. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 227,480">

36. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 227,480">

37. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 227,480">

38. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 5.1 s after click at 227,480">

39. 👁 watched, 6.1 s after click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 227,480">

40. 👁 watched, 7.1 s after click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 7.1 s after click at 227,480">

41. 👁 watched, click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 840,712">

42. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 840,712">

43. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 840,712">

44. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.1 s after click at 840,712">

45. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 4.1 s after click at 840,712">

46. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 5.1 s after click at 840,712">

47. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 6.1 s after click at 840,712">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
