# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** Tapping Woke up within a minute of the start showed Logged "Sleep cancelled" over "Slept &lt;1m" (spoken "Slept less than a minute") in one run, and over "Slept 1m" (spoken "Slept 1 minute") in a second run that crossed from 10:18 to 10:19, both with Undo and no time to change. Turning the crown on the second run's Logged opened nothing. Now that Logged has closed, Main's sleep edge button reads "Start sleep", read by the screen reader as "Start sleep · button" with no state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up within a minute cancels the sleep on the watch
Given a sleep started a few seconds ago, past the two seconds, its Logged closed
When the parent taps Woke up
Then Logged reads "Sleep cancelled" over how long it lasted in clock minutes: "Slept <1m", spoken "Slept less than a minute", or "Slept 1m" when it crossed a minute's turn (4:20:50 to 4:21:10), with Undo and no time to change
And turning the crown there opens nothing
And once Logged has closed, the sleep edge button reads "Start sleep" with no state, as no sleep is left
```

**Test data**

- a new watch with no feeds, diapers or sleeps
- a sleep started at 10:18 PM and ended within the same clock minute (cancelled, "Slept &lt;1m")
- a second sleep started at 10:18 PM and ended a few seconds later at 10:19 PM (cancelled, "Slept 1m"), with the harness clock on "0.85 s a step"

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. 👁 watched, 0.6 s after click at 90,240<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 90,240">

7. 👁 watched, 1.1 s after click at 90,240<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 90,240">

8. 👁 watched, click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 75,712">

9. after: click at 90,240<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 90,240">

10. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,480">

11. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,480">

12. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,480">

13. after: click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,480">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,494">

16. 👁 watched, click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 950,712">

17. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 950,712">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 950,712">

21. after: click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,494">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

25. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 950,712">

26. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 950,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 950,712">

29. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 950,712">

30. after: click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, click at 227,480<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 227,480">

33. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,480">

34. 👁 watched, click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 950,712">

35. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 950,712">

36. 👁 watched, scroll down at 227,345<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, scroll down at 227,345">

37. 👁 watched, 0.7 s after scroll down at 227,345<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after scroll down at 227,345">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.7 s after click at 950,712">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.7 s after click at 950,712">

42. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.3 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
