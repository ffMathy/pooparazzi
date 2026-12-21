# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** Tapping Woke up within two seconds of the sleep's start changed nothing. The screens watched after the tap showed the notice "Asleep" over "Already asleep since 5:39 AM" in place of Today. About 2 s later (7 steps of 0.3 s) the notice is gone and Today is back. The sleep still runs ("Asleep since 5:39 AM", "just now"), and the sleep button still reads "Woke up", spoken "Woke up, end sleep · Asleep since 5:39 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- a sleep started at 5:39 AM (stepped clock, 0.3 s a step), its Sleep started receipt closed with Done

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,711">

5. after: click at 918,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 918,711">

6. after: click at 918,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 918,711">

7. after: click at 787,711<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 787,711">

8. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 159,641">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 159,641">

11. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,641">

12. 👁 watched, click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 233,647">

13. after: click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,641">

14. after: click at 918,711<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,711">

15. after: click at 787,711<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 787,711">

16. after: click at 787,711<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 787,711">

17. after: click at 918,711<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,711">

18. after: click at 918,711<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,711">

19. 👁 watched, 0.7 s after click at 159,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 159,641">

20. 👁 watched, 1.5 s after click at 159,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.5 s after click at 159,641">

21. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 159,641">

22. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.2 s after click at 159,641">

23. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 159,641">

24. 👁 watched, click at 918,711<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 918,711">

25. after: click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,641">

26. after: click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,641">

27. after: click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 233,647">

28. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 159,641">

29. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,641">

30. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 159,641">

31. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 159,641">

32. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.6 s after click at 159,641">

33. 👁 watched, click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 233,647">

34. after: click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,641">

35. after: click at 787,711<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 787,711">

36. after: click at 918,711<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 918,711">

37. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 159,641">

38. 👁 watched, 1.2 s after click at 159,641<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.2 s after click at 159,641">

39. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.7 s after click at 159,641">

40. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 159,641">

41. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.6 s after click at 159,641">

42. 👁 watched, click at 918,711<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 918,711">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
