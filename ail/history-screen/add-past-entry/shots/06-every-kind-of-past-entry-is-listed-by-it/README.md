# AddPastEntry · every kind of past entry is listed by its kind

✅ **Holds.** History on "Yesterday · Sun 20 Dec" lists, newest first: "Pee + poop" 12:00 PM, "Diaper" 11:00 AM, "Breast · Left" 10:00 AM, "Food" 9:00 AM and "Bottle · Milk" 8:00 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past entry is listed by its kind
Given past entries yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM, a Breast on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop", "Diaper", "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- on a fresh US install, five past entries added yesterday through Add entry: a Bottle of Milk at 8:00 AM, a Food feed at 9:00 AM, a Breast feed on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM, and a diaper with Pee and Poop at 12:00 PM

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 159,207<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,207">

8. after: click at 75,450<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,450">

9. after: click at 259,252<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,252">

10. after: click at 237,337<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,337">

11. after: click at 146,305<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 146,305">

12. after: click at 88,274<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 88,274">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 252,50<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 252,50">

15. after: click at 250,377<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 250,377">

16. after: click at 233,614<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,614">

17. after: wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1 s">

18. after: click at 36,78<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 36,78">

19. after: wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 1 s">

20. after: click at 253,204<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 253,204">

21. after: click at 146,305<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 146,305">

22. after: click at 76,233<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 76,233">

23. after: click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,151">

24. after: click at 252,50<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 252,50">

25. after: click at 250,377<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 250,377">

26. after: click at 233,614<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 233,614">

27. after: wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1 s">

28. after: click at 243,654<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 243,654">

29. after: click at 65,207<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 65,207">

30. after: click at 86,476<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 86,476">

31. after: click at 146,305<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 146,305">

32. after: click at 88,192<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 88,192">

33. after: click at 159,151<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 159,151">

34. after: click at 252,50<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 252,50">

35. after: click at 250,377<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 250,377">

36. after: click at 233,614<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 233,614">

37. after: wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: after: wait 1 s">

38. after: click at 243,654<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 243,654">

39. after: click at 253,125<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 253,125">

40. after: click at 146,224<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 146,224">

41. after: click at 117,162<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 117,162">

42. after: click at 159,151<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 159,151">

43. after: click at 252,50<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 252,50">

44. after: click at 250,377<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 250,377">

45. after: click at 233,614<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 233,614">

46. after: wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: after: wait 1 s">

47. after: click at 243,654<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 243,654">

48. after: click at 253,126<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 253,126">

49. after: click at 87,362<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 87,362">

50. after: click at 231,362<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 231,362">

51. after: click at 146,224<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 146,224">

52. after: click at 159,151<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 159,151">

53. after: click at 159,151<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 159,151">

54. after: click at 250,377<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 250,377">

55. after: click at 233,614<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 233,614">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="every kind of past entry is listed by its kind: the final screen">
