# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** With Pee and Poop ticked and −5m tapped twice, the open sheet read "3:13 PM · was 3:23 PM", 10 minutes before the time now. After Save, Home's diaper row reads "Both" over "10m · 3:13 PM", and Today counts 1 pee and 1 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving pee and poop, nudged earlier
Given the Diaper sheet opened now
When the parent ticks Pee and Poop, taps −5m twice and taps Save
Then while the sheet is open its time reads 10 minutes ago, followed by "was" and the time now
And Home's diaper row reads "Both" over 10 minutes and the change's time
And Today counts 1 pee and 1 poop
```

**Test data**

- a fresh install (New: US) with onboarding and the tour skipped, and nothing logged
- one diaper change with pee and poop, opened at 3:23 PM and nudged back to 3:13 PM

**Steps** (40)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 233,553">

9. 👁 watched, 0.8 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.8 s after click at 233,553">

10. 👁 watched, click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 87,566">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. after: click at 232,566<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 232,566">

13. after: click at 195,272<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 195,272">

14. after: click at 195,272<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 195,272">

15. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 233,647">

16. 👁 watched, click at 711,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 711,712">

17. after: click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,647">

18. 👁 watched, click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 160,429">

19. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 160,429">

20. 👁 watched, click at 288,23<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 288,23">

21. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.2 s after click at 288,23">

22. 👁 watched, click at 711,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 711,712">

23. after: click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 359,712">

24. after: click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 830,712">

25. after: click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 830,712">

26. after: click at 830,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 830,712">

27. after: click at 830,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 830,712">

28. after: click at 830,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 830,712">

29. after: click at 830,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 830,712">

30. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.1 s after click at 359,712">

31. 👁 watched, click at 160,429<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 160,429">

32. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 160,429">

33. 👁 watched, click at 288,23<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 288,23">

34. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.2 s after click at 288,23">

35. 👁 watched, click at 711,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 711,712">

36. after: click at 359,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 359,712">

37. after: click at 830,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 830,712">

38. after: click at 232,566<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 232,566">

39. after: click at 195,272<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 195,272">

40. after: click at 195,272<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 195,272">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
