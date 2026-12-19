# ForgotToLog · a late Start sleep is offered its expected start

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a late Start sleep is offered its expected start
Given sleeps of 15 minutes with 15 minutes awake between them at about this time of day, three on each of the two days before today and two on the day before those, and a sleep today that ended 25 minutes ago
When the parent taps Start sleep
Then the receipt offers "Expected" with the time 15 minutes after that wake-up, to the nearest 5 minutes
And a tap on it moves the sleep's start there: the time line reads it followed by "was" and the time now, and the Lamp reads "Asleep" since then
```

**Test data**

- typed “02”
- typed “2”
- typed “17”
- typed “7”
- typed “04”
- typed “4”
- typed “0”

**Steps** (56)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,322">

3. after: click at 204,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,26">

4. after: click at 243,654<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 243,654">

5. after: click at 66,128<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 66,128">

6. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 259,171">

7. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 259,171">

8. 👁 watched, click at 237,256<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 237,256">

9. after: click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,171">

10. after: click at 259,330<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 259,330">

11. after: click at 237,415<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 237,415">

12. after: click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,615">

13. after: click at 36,78<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 36,78">

14. after: click at 243,654<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 243,654">

15. after: click at 66,126<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 66,126">

16. after: click at 145,224<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 145,224">

17. after: click at 64,376<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 64,376">

18. after: type “02” at 182,63<br>
   <img src="step-18.png" width="512" alt="step 18: after: type “02” at 182,63">

19. after: type “2”<br>
   <img src="step-19.png" width="512" alt="step 19: after: type “2”">

20. after: click at 250,147<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 250,147">

21. after: click at 145,383<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 145,383">

22. after: click at 64,376<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 64,376">

23. after: type “17” at 182,63<br>
   <img src="step-23.png" width="512" alt="step 23: after: type “17” at 182,63">

24. after: type “7”<br>
   <img src="step-24.png" width="512" alt="step 24: after: type “7”">

25. after: click at 250,147<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 250,147">

26. after: click at 233,615<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 233,615">

27. after: click at 243,654<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 243,654">

28. after: click at 66,124<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 66,124">

29. after: click at 145,224<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 145,224">

30. after: click at 64,376<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 64,376">

31. after: type “04” at 83,63<br>
   <img src="step-31.png" width="512" alt="step 31: after: type “04” at 83,63">

32. after: type “4” at 83,63<br>
   <img src="step-32.png" width="512" alt="step 32: after: type “4” at 83,63">

33. after: type “02” at 182,63<br>
   <img src="step-33.png" width="512" alt="step 33: after: type “02” at 182,63">

34. after: press BackSpace<br>
   <img src="step-34.png" width="512" alt="step 34: after: press BackSpace">

35. after: type “02”<br>
   <img src="step-35.png" width="512" alt="step 35: after: type “02”">

36. after: type “2”<br>
   <img src="step-36.png" width="512" alt="step 36: after: type “2”">

37. after: click at 250,147<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 250,147">

38. after: click at 52,283<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 52,283">

39. after: click at 52,283<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 52,283">

40. after: click at 52,283<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 52,283">

41. after: click at 124,283<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 124,283">

42. after: click at 124,283<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 124,283">

43. after: click at 124,283<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 124,283">

44. after: click at 267,442<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 267,442">

45. after: click at 267,442<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 267,442">

46. after: click at 267,442<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 267,442">

47. after: click at 267,442<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 267,442">

48. after: click at 267,442<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 267,442">

49. after: click at 196,442<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 196,442">

50. after: click at 196,442<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 196,442">

51. after: click at 233,615<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 233,615">

52. after: click at 243,654<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 243,654">

53. after: click at 66,124<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 66,124">

54. 👁 watched, 0.6 s after click at 249,171<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 249,171">

55. 👁 watched, 1.1 s after click at 249,171<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 249,171">

56. 👁 watched, click at 247,295<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 247,295">

**The screen it ended on**, after: click at 249,171

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
