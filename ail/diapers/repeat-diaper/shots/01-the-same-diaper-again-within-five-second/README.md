# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second Diaper → Pee → Save, which came within 5 s of the first Diaper tap on a 0.3 s-a-step clock, the notice showed "Pee" over "Already logged at 2:37 PM", the first change's time. About 2 s later (7 steps of 0.3 s) the notice is gone. Today is back in its place and reads 0 feeds, 1 pee, 0 poop, &lt;1m sleep. The last diaper row still shows Pee · just now · 2:37 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent taps Diaper again within five seconds of the first tap on Diaper, and saves a pee
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a fresh US install with onboarding skipped, one pee saved from the Diaper sheet at 2:37 PM, then a second pee saved right after it

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 787,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 787,712">

7. after: click at 918,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 918,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

10. after: click at 364,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 364,712">

11. after: click at 787,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 787,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 918,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 233,647">

20. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 233,647">

21. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.7 s after click at 233,647">

22. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 233,647">

23. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 233,647">

24. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 233,647">

25. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.6 s after click at 233,647">

26. 👁 watched, click at 364,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 364,712">

27. after: click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 233,647">

28. after: click at 787,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 787,712">

29. after: click at 787,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 787,712">

30. after: click at 918,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 918,712">

31. after: click at 918,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 918,712">

32. after: click at 918,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 918,712">

33. after: click at 918,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 918,712">

34. after: click at 918,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 918,712">

35. after: click at 918,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 918,712">

36. after: click at 918,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 918,712">

37. after: click at 87,565<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 87,565">

38. 👁 watched, 0.5 s after click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.5 s after click at 233,647">

39. 👁 watched, 1 s after click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1 s after click at 233,647">

40. 👁 watched, 1.4 s after click at 233,647<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.4 s after click at 233,647">

41. 👁 watched, 1.8 s after click at 233,647<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.8 s after click at 233,647">

42. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 233,647">

43. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.6 s after click at 233,647">

44. 👁 watched, 2.9 s after click at 233,647<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.9 s after click at 233,647">

45. 👁 watched, click at 918,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
