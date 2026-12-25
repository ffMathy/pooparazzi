# Watch · main while the baby sleeps

✅ **Holds.** With a sleep since 8:28 AM, at 8:38 Main's title line read "Asleep 10m" and the edge button "Woke up" over the history icon and 10m, spoken "Asleep, 10 minutes, since 8:28 AM". Now at 8:39, once the minute turned, the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 8:28 AM", and the edge button reads "Woke up" over the history icon and 11m, spoken "Woke up, end sleep" in the state "Asleep since 8:28 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- a running sleep started on the watch at 8:35 AM, its start then edited on the phone to 8:28 AM so that it was 10 minutes old at 8:38 AM

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 240,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,382">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 950,712">

8. 👁 watched, click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 950,712">

9. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 950,712">

10. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 950,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 840,712">

13. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 840,712">

14. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 840,712">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 840,712">

17. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 840,712">

18. 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 494,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 494,712">

21. after: click at 160,131<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 160,131">

22. after: click at 52,305<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 52,305">

23. after: click at 52,234<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 52,234">

24. after: click at 52,234<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 52,234">

25. after: click at 195,234<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 195,234">

26. after: click at 195,234<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 195,234">

27. after: click at 195,234<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 195,234">

28. after: click at 233,614<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 233,614">

29. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 912,712">

30. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 912,712">

31. 👁 watched, 3.1 s after click at 912,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 912,712">

32. 👁 watched, wait 15 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, wait 15 s">

33. after: click at 912,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 912,712">

34. 👁 watched, 5.1 s after wait 15 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after wait 15 s">

35. 👁 watched, wait 15 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, wait 15 s">

36. 👁 watched, 5.1 s after wait 15 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 5.1 s after wait 15 s">

37. 👁 watched, 10.1 s after wait 15 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 10.1 s after wait 15 s">

**The screen it ended on**, after: wait 15 s

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
