# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** Right after the second Pee save, which came within seconds of the first Diaper tap, the watched screens showed the notice "Pee" over "Already logged at 6:27 AM", the first change's time. Once the stepped clock let the time pass, the notice was gone and Today was back in its place reading 0 feeds, 1 pee, 0 poop, &lt;1m sleep, with Pee · 6:27 AM as the last diaper.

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

- a fresh US install (onboarding skipped) with one pee logged from the Diaper sheet at 6:27 AM, then a second pee saved from the Diaper sheet seconds later

**Steps** (40)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. after: click at 364,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 364,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 787,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 787,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

10. after: click at 918,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 918,712">

11. after: click at 787,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 787,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 87,566<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 87,566">

14. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 233,647">

15. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.2 s after click at 233,647">

16. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 233,647">

17. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.2 s after click at 233,647">

18. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 233,647">

19. 👁 watched, 3.2 s after click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.2 s after click at 233,647">

20. 👁 watched, click at 364,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 364,712">

21. after: click at 233,647<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 233,647">

22. after: click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,429">

23. after: click at 288,22<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 288,22">

24. after: click at 787,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 787,712">

25. after: click at 787,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 787,712">

26. after: click at 918,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 918,712">

27. after: click at 87,566<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 87,566">

28. after: click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 233,647">

29. after: click at 918,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 918,712">

30. after: click at 918,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 918,712">

31. 👁 watched, 0.5 s after click at 233,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.5 s after click at 233,647">

32. 👁 watched, 1 s after click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1 s after click at 233,647">

33. 👁 watched, 1.4 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.4 s after click at 233,647">

34. 👁 watched, 1.8 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.8 s after click at 233,647">

35. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.2 s after click at 233,647">

36. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 233,647">

37. 👁 watched, 2.9 s after click at 233,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.9 s after click at 233,647">

38. 👁 watched, 3.4 s after click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.4 s after click at 233,647">

39. 👁 watched, 3.8 s after click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.8 s after click at 233,647">

40. 👁 watched, click at 918,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
