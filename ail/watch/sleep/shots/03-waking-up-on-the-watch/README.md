# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 9:03, Logged read "Woke up at 9:03 PM" over "Slept 10m", spoken "Slept 10 minutes", with Undo (seen on the earlier watched screens). Logged has now closed and the sleep edge button reads "Start sleep", spoken "Start sleep · Awake since 9:03 PM · button", with the watch's clock at 9:03. Not judged, as the scenario doesn't mention it: the button also shows a history icon with "7m".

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

- a running sleep whose start was moved back to 8:53 PM, 10 minutes before the watch's clock (9:03 PM), then ended with Woke up at 9:03 PM

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: scroll up at 228,345<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll up at 228,345">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: scroll down at 228,345<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 228,345">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. 👁 watched, 0.6 s after click at 228,490<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 228,490">

9. 👁 watched, 1.1 s after click at 228,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 228,490">

10. 👁 watched, 1.6 s after click at 228,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 228,490">

11. 👁 watched, 2.1 s after click at 228,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 228,490">

12. 👁 watched, 2.6 s after click at 228,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 228,490">

13. 👁 watched, 3.1 s after click at 228,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 228,490">

14. 👁 watched, 3.6 s after click at 228,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.6 s after click at 228,490">

15. 👁 watched, 4.1 s after click at 228,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 228,490">

16. 👁 watched, 4.6 s after click at 228,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.6 s after click at 228,490">

17. 👁 watched, 5.1 s after click at 228,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 5.1 s after click at 228,490">

18. 👁 watched, 5.6 s after click at 228,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.6 s after click at 228,490">

19. 👁 watched, 6.1 s after click at 228,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 6.1 s after click at 228,490">

20. 👁 watched, 6.6 s after click at 228,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.6 s after click at 228,490">

21. 👁 watched, 7.1 s after click at 228,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 7.1 s after click at 228,490">

22. 👁 watched, 7.6 s after click at 228,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 7.6 s after click at 228,490">

23. 👁 watched, click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 950,712">

24. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 950,712">

25. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 950,712">

26. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 950,712">

27. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 950,712">

28. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after click at 950,712">

29. 👁 watched, click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 840,712">

30. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 840,712">

31. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 840,712">

32. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 840,712">

33. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 840,712">

34. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.6 s after click at 840,712">

35. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 840,712">

36. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.6 s after click at 840,712">

37. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 840,712">

38. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.6 s after click at 840,712">

39. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.1 s after click at 840,712">

40. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 5.6 s after click at 840,712">

41. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 6.1 s after click at 840,712">

42. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 6.6 s after click at 840,712">

43. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 7.1 s after click at 840,712">

44. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 7.6 s after click at 840,712">

45. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 228,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
