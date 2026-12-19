# AddPastEntry · every kind of past entry is listed by its kind

✅ **Holds.** History on "Yesterday · Fri 18 Dec" lists "Pee + poop" 12:00 PM, "Diaper" 11:00 AM, "Breast · Left" 10:00 AM, "Food" 9:00 AM and "Bottle · Milk" 8:00 AM. They are newest first and each shows its time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past entry is listed by its kind
Given past entries yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM, a Breast on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop", "Diaper", "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- yesterday (Fri 18 Dec): Bottle with Milk at 8:00 AM
- yesterday: Food at 9:00 AM
- yesterday: Breast, Left side, at 10:00 AM
- yesterday: Diaper with nothing ticked at 11:00 AM
- yesterday: Diaper with Pee and Poop ticked at 12:00 PM

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 159,204<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,204">

8. after: click at 75,449<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,449">

9. after: click at 259,252<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,252">

10. after: click at 237,336<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,336">

11. after: click at 159,305<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,305">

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

17. after: wait 1.5 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1.5 s">

18. after: click at 36,78<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 36,78">

19. after: click at 243,654<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 243,654">

20. after: click at 253,204<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 253,204">

21. after: click at 159,305<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,305">

22. after: click at 77,233<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 77,233">

23. after: click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,151">

24. after: click at 252,50<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 252,50">

25. after: click at 250,377<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 250,377">

26. after: click at 233,614<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 233,614">

27. after: wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1.5 s">

28. after: click at 243,654<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 243,654">

29. after: click at 65,204<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 65,204">

30. after: click at 86,476<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 86,476">

31. after: click at 145,305<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 145,305">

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

37. after: wait 1.5 s<br>
   <img src="step-37.png" width="512" alt="step 37: after: wait 1.5 s">

38. after: click at 243,654<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 243,654">

39. after: click at 252,126<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 252,126">

40. after: click at 159,224<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 159,224">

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

46. after: wait 1.5 s<br>
   <img src="step-46.png" width="512" alt="step 46: after: wait 1.5 s">

47. after: click at 243,654<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 243,654">

48. after: click at 252,124<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 252,124">

49. after: click at 87,362<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 87,362">

50. after: click at 232,362<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 232,362">

51. after: click at 145,224<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 145,224">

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
