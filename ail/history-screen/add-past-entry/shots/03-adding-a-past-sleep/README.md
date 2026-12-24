# AddPastEntry · adding a past sleep

✅ **Holds.** After Save the sheet closed and History stayed on "Today · Thu 24 Dec", still reading "Nothing logged on this day."; tapping Previous day shows "Yesterday · Wed 23 Dec" listing "Sleep · 1h 00m", 1:00 PM – 2:00 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a past sleep
Given a new install, on History
When the parent adds a sleep yesterday from 1:00 PM to 2:00 PM and taps Save
Then the sheet closes on today, "Nothing logged on this day." still reads, and Previous day lists "Sleep · 1h 00m"
```

**Test data**

- a fresh US install with onboarding and the intro tour skipped
- a past sleep yesterday (Wed 23 Dec) from 1:00 PM to 2:00 PM, added through Add entry

**Steps** (52)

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

8. 👁 watched, click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 204,26">

9. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 204,26">

10. 👁 watched, click at 243,654<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 243,654">

11. 👁 watched, 1.1 s after click at 243,654<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 243,654">

12. 👁 watched, click at 65,125<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 65,125">

13. 👁 watched, 1.1 s after click at 65,125<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 65,125">

14. 👁 watched, click at 260,171<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 260,171">

15. 👁 watched, 0.8 s after click at 260,171<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.8 s after click at 260,171">

16. 👁 watched, click at 237,256<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 237,256">

17. 👁 watched, 0.8 s after click at 237,256<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.8 s after click at 237,256">

18. 👁 watched, click at 260,330<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 260,330">

19. 👁 watched, 0.8 s after click at 260,330<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.8 s after click at 260,330">

20. 👁 watched, click at 237,415<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 237,415">

21. 👁 watched, 0.8 s after click at 237,415<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.8 s after click at 237,415">

22. 👁 watched, click at 148,225<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 148,225">

23. 👁 watched, 0.8 s after click at 148,225<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.8 s after click at 148,225">

24. 👁 watched, click at 252,83<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 252,83">

25. 👁 watched, 0.6 s after click at 252,83<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 252,83">

26. 👁 watched, 1.1 s after click at 252,83<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 252,83">

27. after: click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 359,712">

28. 👁 watched, 0.6 s after click at 200,162<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 200,162">

29. 👁 watched, click at 159,151<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 159,151">

30. 👁 watched, 0.6 s after click at 159,151<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 159,151">

31. 👁 watched, click at 250,377<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 250,377">

32. 👁 watched, 0.6 s after click at 250,377<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 250,377">

33. 👁 watched, click at 148,384<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 148,384">

34. 👁 watched, 0.6 s after click at 148,384<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 148,384">

35. 👁 watched, 1.1 s after click at 148,384<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 148,384">

36. after: click at 200,162<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 200,162">

37. 👁 watched, 0.6 s after click at 252,83<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 252,83">

38. 👁 watched, 1.1 s after click at 252,83<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 252,83">

39. after: click at 252,83<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 252,83">

40. 👁 watched, 0.6 s after click at 230,192<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 230,192">

41. 👁 watched, click at 159,151<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 159,151">

42. 👁 watched, 0.6 s after click at 159,151<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 159,151">

43. 👁 watched, click at 250,377<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 250,377">

44. 👁 watched, 0.6 s after click at 250,377<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 250,377">

45. 👁 watched, click at 234,615<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 234,615">

46. 👁 watched, 0.6 s after click at 234,615<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 234,615">

47. 👁 watched, 1.1 s after click at 234,615<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 234,615">

48. 👁 watched, 1.6 s after click at 234,615<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 234,615">

49. 👁 watched, click at 36,78<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 36,78">

50. 👁 watched, 0.6 s after click at 36,78<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 36,78">

51. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 36,78">

52. 👁 watched, 1.6 s after click at 36,78<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 36,78">

**The screen it ended on**, after: click at 230,192

<img src="final.png" width="512" alt="adding a past sleep: the final screen">
