# SignInLink · the link in the email signs in

✅ **Holds.** With the Account screen reading "Check your email" for parent@example.com, opening the link in Mail showed the consent "Back up to Google Firebase?" for parent@example.com. After "I agree", Home appeared with its cloud icon spoken "Backed up · 7:35 AM", and the Settings › Account row now reads "parent@example.com" over "Backed up · 7:35 AM" (the time of the backup, in the US phone's 12-hour format).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the link in the email signs in
Given the Account screen reading "Check your email" for parent@example.com
When the parent opens the link in the email on this phone
Then the consent asks "Back up to Google Firebase?" for parent@example.com
And after "I agree", Home, its cloud icon spoken "Backed up · 14:31" (the time of the backup), and Settings › Account's row reads "parent@example.com" over "Backed up · 14:31"
```

**Test data**

- typed “parent@example.com”
- a new US install with the backup build, continued without an account, with no baby added
- a sign-in link sent to parent@example.com from Settings › Account and opened from the phone's Mail

**Steps** (66)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 605,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 605,712">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, type “parent@example.com” at 159,588">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 159,643<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,643">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. after: click at 136,390<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 136,390">

12. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,118">

13. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 159,118">

14. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 159,118">

15. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 159,118">

16. 👁 watched, 5.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 159,118">

17. 👁 watched, click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,554">

18. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,554">

19. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 159,554">

20. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 159,554">

21. 👁 watched, 4.1 s after click at 159,554<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 159,554">

22. 👁 watched, 5.1 s after click at 159,554<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.1 s after click at 159,554">

23. 👁 watched, 6.1 s after click at 159,554<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 159,554">

24. 👁 watched, 7.1 s after click at 159,554<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.1 s after click at 159,554">

25. 👁 watched, click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 359,712">

26. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 359,712">

27. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 359,712">

28. 👁 watched, click at 159,337<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,337">

29. 👁 watched, 1.1 s after click at 159,337<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,337">

30. 👁 watched, 2.1 s after click at 159,337<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 159,337">

31. 👁 watched, click at 159,429<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 159,429">

32. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 159,429">

33. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 159,429">

34. 👁 watched, click at 288,23<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 288,23">

35. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 288,23">

36. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 288,23">

37. 👁 watched, click at 289,27<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 289,27">

38. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 289,27">

39. 👁 watched, click at 159,125<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 159,125">

40. 👁 watched, 1.1 s after click at 159,125<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 159,125">

41. 👁 watched, type “parent@example.com” at 159,331<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, type “parent@example.com” at 159,331">

42. after: click at 159,118<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 159,118">

43. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 159,386">

44. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 159,386">

45. 👁 watched, click at 160,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 160,712">

46. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 160,712">

47. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 160,712">

48. after: click at 159,386<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 159,386">

49. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 136,390">

50. 👁 watched, click at 159,118<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 159,118">

51. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 159,118">

52. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 159,118">

53. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.1 s after click at 159,118">

54. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 4.1 s after click at 159,118">

55. 👁 watched, 5.1 s after click at 159,118<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 5.1 s after click at 159,118">

56. 👁 watched, click at 159,554<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 159,554">

57. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 159,554">

58. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after click at 159,554">

59. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.1 s after click at 159,554">

60. 👁 watched, 4.1 s after click at 159,554<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 4.1 s after click at 159,554">

61. 👁 watched, 5.1 s after click at 159,554<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 5.1 s after click at 159,554">

62. 👁 watched, 6.1 s after click at 159,554<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 6.1 s after click at 159,554">

63. 👁 watched, 7.1 s after click at 159,554<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 7.1 s after click at 159,554">

64. 👁 watched, click at 289,27<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 289,27">

65. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 289,27">

66. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="the link in the email signs in: the final screen">
