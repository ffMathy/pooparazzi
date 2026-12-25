# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again right after the first food feed showed Logged reading "Food at 3:20 PM" (the first feed's time) over "Already logged", so no second feed was logged. Once Logged closed by itself, Main's Feed row reads "just now", spoken "Feed. Last feed, food, just now, at 3:20 PM", with the watch clock still at 3:20, within the feed's minute.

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

- an untyped feed at 3:20 PM, already on the watch from before
- an earlier food feed at 3:20 PM, logged on a first attempt at the setup
- a breast feed at 3:20 PM, logged by a mis-tap and removed with Undo
- a fresh food feed at 3:20 PM, logged on the watch just before the repeat, with the app's clock slowed to 0.85 s a step

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,484">

8. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,484">

9. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,484">

10. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,484">

11. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,484">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

15. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 950,712">

18. 👁 watched, click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,271">

19. 👁 watched, 0.5 s after click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.5 s after click at 227,271">

20. 👁 watched, 0.9 s after click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.9 s after click at 227,271">

21. 👁 watched, click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 227,484">

22. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 227,484">

23. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.9 s after click at 227,484">

24. 👁 watched, click at 75,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 75,712">

25. 👁 watched, 0.5 s after click at 75,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 75,712">

26. 👁 watched, 0.9 s after click at 75,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.9 s after click at 75,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. 👁 watched, 0.5 s after click at 227,271<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.5 s after click at 227,271">

29. 👁 watched, click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,484">

30. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,484">

31. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,484">

32. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,484">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 950,712">

35. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 950,712">

36. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 950,712">

37. 👁 watched, click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 950,712">

38. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 950,712">

39. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 950,712">

40. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 950,712">

41. 👁 watched, click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 950,712">

42. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 950,712">

43. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 950,712">

44. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 950,712">

45. 👁 watched, click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 950,712">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 950,712">

48. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 950,712">

49. 👁 watched, click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 950,712">

50. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 950,712">

51. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 950,712">

52. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 950,712">

53. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,271

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
