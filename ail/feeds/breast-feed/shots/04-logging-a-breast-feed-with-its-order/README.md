# BreastFeed · logging a breast feed with its order

✅ **Holds.** After Log feed the sheet closed and no receipt appeared in 4 s of watching. The Lamp reads "Last fed" over "21 m" with "11:37 AM · Left → Right". 11:37 is 20 minutes before the sheet opened at 11:57; a minute passed on the clock during setup. The screen reader says "Last feed, breast, left then right, 21 minutes ago, at 11:37 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- a fresh install with onboarding skipped
- a breast feed nudged back 20 minutes (11:57 → 11:37 AM) with Left then Right ticked

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,417<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,417">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 52,371<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,371">

6. after: click at 195,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 195,371">

7. after: click at 159,431<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,431">

8. after: click at 86,565<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,565">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 233,647">

11. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,647">

12. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 233,647">

13. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 233,647">

14. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 233,647">

15. 👁 watched, click at 394,711<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 394,711">

16. after: click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,647">

17. after: click at 159,429<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,429">

18. after: click at 288,22<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 288,22">

19. after: click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 85,553">

20. after: click at 52,604<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 52,604">

21. after: click at 394,711<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 394,711">

22. after: click at 159,429<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,429">

23. after: click at 288,22<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 288,22">

24. after: click at 85,553<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 85,553">

25. after: click at 52,543<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 52,543">

26. after: click at 52,371<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 52,371">

27. after: click at 195,371<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 195,371">

28. after: wait 1.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1.5 s">

29. after: click at 86,565<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 86,565">

30. after: click at 231,565<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 231,565">

31. 👁 watched, 0.9 s after click at 233,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.9 s after click at 233,647">

32. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.7 s after click at 233,647">

33. 👁 watched, 2.5 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.5 s after click at 233,647">

34. 👁 watched, 3.3 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.3 s after click at 233,647">

35. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
