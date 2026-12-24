# WatchLogged · logged closes after five seconds

✅ **Holds.** With nothing tapped, Logged still read "Food at 7:02 AM" 4.1 s (and 5.1 s) after the log. By 5.6 s Main was back, its clock at 7:03 and the Feed row reading "1m", which is the clock minutes since the 7:02 feed; the minute had just turned over, so "just now" no longer applied.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged closes after five seconds
Given a food feed logged on the watch just now
When the parent does nothing
Then Logged still reads "Food at" its time four seconds later
And after five seconds Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 7:00 AM (first run, while switching the clock to real time)
- a food feed logged on the watch at 7:02 AM, with the clock on real time and the phone in reach (the run judged)

**Steps** (48)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after wait 0.5 s">

4. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after wait 0.5 s">

5. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after wait 0.5 s">

6. 👁 watched, click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 950,712">

7. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 950,712">

8. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 950,712">

9. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 950,712">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. after: wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.5 s">

12. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,484">

13. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,484">

14. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,484">

15. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,484">

16. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,484">

17. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,484">

18. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,484">

19. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,484">

20. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.6 s after click at 227,484">

21. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 227,484">

22. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.6 s after click at 227,484">

23. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 227,484">

24. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.6 s after click at 227,484">

25. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 7.1 s after click at 227,484">

26. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 7.6 s after click at 227,484">

27. 👁 watched, click at 227,271<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 227,271">

28. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,271">

29. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 227,271">

30. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 227,271">

31. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 227,271">

32. after: click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,484">

33. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,484">

34. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,484">

35. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,484">

36. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,484">

37. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 227,484">

38. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 227,484">

39. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.6 s after click at 227,484">

40. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.1 s after click at 227,484">

41. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.6 s after click at 227,484">

42. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 5.1 s after click at 227,484">

43. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.6 s after click at 227,484">

44. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 6.1 s after click at 227,484">

45. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.6 s after click at 227,484">

46. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 7.1 s after click at 227,484">

47. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 7.6 s after click at 227,484">

48. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="logged closes after five seconds: the final screen">
