# AddPastEntry · every kind of past entry is listed by its kind

✅ **Holds.** History on 'Yesterday · Sat 19 Dec' lists "Pee + poop" 12:00 PM, "Diaper" 11:00 AM, "Breast · Left" 10:00 AM, "Food" 9:00 AM and "Bottle · Milk" 8:00 AM, newest first, each with its time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past entry is listed by its kind
Given past entries yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM, a Breast on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop", "Diaper", "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- five past entries yesterday added through Add entry: Bottle of Milk at 8:00 AM, Food at 9:00 AM, Breast on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM, a diaper with Pee and Poop at 12:00 PM

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 159,205<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,205">

8. after: click at 75,450<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,450">

9. after: click at 259,251<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,251">

10. after: click at 237,336<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,336">

11. after: click at 160,305<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,305">

12. after: click at 88,274<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 88,274">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 250,377<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,377">

15. after: click at 233,614<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 233,614">

16. after: click at 243,654<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 243,654">

17. after: click at 253,205<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 253,205">

18. after: click at 259,251<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 259,251">

19. after: click at 237,336<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 237,336">

20. after: click at 160,305<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,305">

21. after: click at 77,233<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 77,233">

22. after: click at 250,377<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 250,377">

23. after: click at 233,614<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 233,614">

24. after: click at 243,654<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 243,654">

25. after: click at 65,204<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 65,204">

26. after: click at 86,476<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 86,476">

27. after: click at 259,251<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 259,251">

28. after: click at 237,336<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 237,336">

29. after: click at 160,305<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 160,305">

30. after: click at 88,192<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 88,192">

31. after: click at 159,150<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,150">

32. after: click at 250,377<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 250,377">

33. after: click at 233,614<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 233,614">

34. after: click at 243,654<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 243,654">

35. after: click at 253,128<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 253,128">

36. after: click at 259,171<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 259,171">

37. after: click at 237,256<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 237,256">

38. after: click at 148,224<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 148,224">

39. after: click at 117,162<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 117,162">

40. after: click at 159,145<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 159,145">

41. after: click at 250,377<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 250,377">

42. after: click at 233,614<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 233,614">

43. after: wait 1 s<br>
   <img src="step-43.png" width="512" alt="step 43: after: wait 1 s">

44. after: click at 243,654<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 243,654">

45. after: click at 253,124<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 253,124">

46. after: click at 87,362<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 87,362">

47. after: click at 231,362<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 231,362">

48. after: click at 259,171<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 259,171">

49. after: click at 237,256<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 237,256">

50. after: click at 148,224<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 148,224">

51. after: click at 159,151<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 159,151">

52. after: click at 159,151<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 159,151">

53. after: click at 252,82<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 252,82">

54. after: click at 250,377<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 250,377">

55. after: click at 233,614<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 233,614">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="every kind of past entry is listed by its kind: the final screen">
