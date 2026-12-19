# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** The second pee was saved within about 3.4 s of the first, with the clock stepped at 0.3 s a step. The notice then read "Pee" over "Already logged at 8:43 PM", the first pee's time, in place of Today. After stepping about 2 s, the notice is gone and Today is back in its place, reading 0 feeds, 1 pee, 0 poop. The Last diaper row still shows Pee · just now · 8:43 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a fresh US install (New: US, onboarding skipped), clock stepped at 0.3 s a step
- one pee saved from the Diaper sheet at 8:43 PM, then a second pee saved about 3.4 s later

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 87,566<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 87,566">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 233,647">

8. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 233,647">

9. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 233,647">

10. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 233,647">

11. 👁 watched, 2.7 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.7 s after click at 233,647">

12. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 233,647">

13. 👁 watched, click at 787,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 787,712">

14. after: click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 233,647">

15. after: click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 364,712">

16. after: click at 159,429<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,429">

17. after: click at 787,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 787,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 918,712">

20. after: click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 918,712">

21. after: click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 918,712">

22. after: click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 918,712">

23. after: click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 918,712">

24. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 233,647">

25. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 233,647">

26. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 233,647">

27. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 233,647">

28. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after click at 233,647">

29. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after click at 233,647">

30. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.6 s after click at 233,647">

31. 👁 watched, click at 364,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 364,712">

32. after: click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 233,647">

33. after: click at 787,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 787,712">

34. after: click at 787,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 787,712">

35. after: click at 159,429<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,429">

36. after: click at 288,22<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 288,22">

37. after: click at 918,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 918,712">

38. after: click at 87,566<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 87,566">

39. after: click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 233,647">

40. after: click at 918,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 918,712">

41. after: click at 87,566<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 87,566">

42. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 233,647">

43. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 233,647">

44. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 233,647">

45. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 233,647">

46. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.6 s after click at 233,647">

47. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.1 s after click at 233,647">

48. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.6 s after click at 233,647">

49. 👁 watched, click at 918,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
