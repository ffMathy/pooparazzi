# WatchFeed · the same feed twice within five seconds

✅ **Holds.** After the second Feed + Food within five seconds, Logged read "Food at 7:50 PM" (the first feed's time) over "Already logged". The phone showed only one feed today, Food at 7:50 PM, so no second feed was logged. With Logged closed, Main's Feed row reads "just now" at 7:50, spoken "Feed. Last feed, food, just now, at 7:50 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed twice within five seconds
Given a food feed logged on the watch two seconds ago
When the parent taps the Feed row and Food again
Then Logged reads "Food at" the first feed's time over "Already logged", and no second feed is logged
And once Logged has closed, Main's Feed row still reads the first feed, how long since it in clock minutes ("just now" within its minute, "1m" once the minute turns)
```

**Test data**

- a fresh app (New: US on the phone), with the clock at 0.85 s a step
- one food feed logged on the watch at 7:50 PM, then Feed and Food tapped again within five seconds

**Steps** (52)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.3 s">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

11. 👁 watched, 0.4 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.4 s after click at 227,484">

12. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.7 s after click at 227,484">

13. 👁 watched, 1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1 s after click at 227,484">

14. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 227,484">

15. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,484">

16. 👁 watched, 1.9 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.9 s after click at 227,484">

17. 👁 watched, 2.2 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.2 s after click at 227,484">

18. 👁 watched, 2.5 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.5 s after click at 227,484">

19. 👁 watched, 2.8 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.8 s after click at 227,484">

20. 👁 watched, wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, wait 1 s">

21. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after wait 1 s">

22. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after wait 1 s">

23. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after wait 1 s">

24. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after wait 1 s">

25. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 5.1 s after wait 1 s">

26. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 6.1 s after wait 1 s">

27. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 7.1 s after wait 1 s">

28. 👁 watched, click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 950,712">

29. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 950,712">

30. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 950,712">

31. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 950,712">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 950,712">

34. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 950,712">

35. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 950,712">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 950,712">

39. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 950,712">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 950,712">

42. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 950,712">

43. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 950,712">

44. 👁 watched, click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 950,712">

45. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 950,712">

46. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 950,712">

47. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.6 s after click at 950,712">

48. 👁 watched, click at 494,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 494,712">

49. after: click at 227,484<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 227,484">

50. 👁 watched, 0.6 s after click at 912,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 912,712">

51. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 912,712">

52. 👁 watched, 1.6 s after click at 912,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 912,712">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
