# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 11:25 PM, Logged read "Woke up at 11:25 PM" over "Slept 10m", spoken "Slept 10 minutes", with an enabled Undo button. Once Logged closed, the sleep edge button read "Start sleep", in the state "Awake since 11:25 PM", the time of the tap (the clock turned to 11:26 afterwards).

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

- typed “sleep 10m to now”
- a running sleep started 10 minutes earlier, at 11:15 PM, made with the phone's Logs box ("sleep 10m to now") and New: US, then synced to the watch

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: drag from 940,712 to 560,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 940,712 to 560,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: wait 6 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 6 s">

7. after: click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 228,191">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,494">

12. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,494">

13. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,494">

14. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,494">

15. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 227,494">

16. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 227,494">

17. 👁 watched, 3.6 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.6 s after click at 227,494">

18. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 227,494">

19. 👁 watched, 4.6 s after click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.6 s after click at 227,494">

20. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 227,494">

21. 👁 watched, 5.6 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.6 s after click at 227,494">

22. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 227,494">

23. 👁 watched, 6.6 s after click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.6 s after click at 227,494">

24. 👁 watched, click at 494,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 494,712">

25. after: click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,494">

26. after: type “sleep 10m to now” at 640,496<br>
   <img src="step-26.png" width="512" alt="step 26: after: type “sleep 10m to now” at 640,496">

27. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 359,712">

28. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 359,712">

29. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after click at 359,712">

30. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 8.1 s after click at 359,712">

31. 👁 watched, click at 912,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 912,712">

32. after: click at 359,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 359,712">

33. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,494">

34. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,494">

35. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,494">

36. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,494">

37. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 227,494">

38. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 227,494">

39. 👁 watched, 3.6 s after click at 227,494<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.6 s after click at 227,494">

40. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.1 s after click at 227,494">

41. 👁 watched, 4.6 s after click at 227,494<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.6 s after click at 227,494">

42. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 5.1 s after click at 227,494">

43. 👁 watched, 5.6 s after click at 227,494<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.6 s after click at 227,494">

44. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 6.1 s after click at 227,494">

45. 👁 watched, 6.6 s after click at 227,494<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.6 s after click at 227,494">

46. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 7.1 s after click at 227,494">

**The screen it ended on**, after: click at 227,494

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
