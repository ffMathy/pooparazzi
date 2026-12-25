# SignInLink · a link that was used

❌ **Does not hold.** Reopening the used link after signing out first shows the prompt "To finish signing in, enter the email address the link was sent to.", as the spec says. But once "parent@example.com" was typed, and before "Sign in" was tapped, the Account screen went back to the ordinary sign-in form: "Continue with Google", an empty Email field and "Email me a sign-in link". The prompt, the typed address and "Sign in" are gone, so the scenario can't be finished, and the screen doesn't say "That link has expired or was already used. Send a new one." In an earlier run from a fresh install, the first reopen after signing out also ended on this ordinary form with no message, seen there after the tap on "Sign in". The message did appear when the link was opened once more in that earlier run, so the failure was seen on the first reopen after sign-out, in both runs.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link that was used
Given a phone that signed in with a link and then signed out
When the parent opens the same link again
Then the Account screen asks "To finish signing in, enter the email address the link was sent to."
When the parent types "parent@example.com" and taps "Sign in"
Then it says "That link has expired or was already used. Send a new one."
```

**Test data**

- typed “parent@example.com”
- a new US install with backup on, signed in as parent@example.com with the emailed sign-in link, then signed out in Settings › Account
- the same sign-in link, the only one in Mail, opened again after signing out

**Steps** (78)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, type “parent@example.com” at 159,588">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,118">

8. 👁 watched, click at 159,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,553">

9. 👁 watched, 2.1 s after click at 159,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,553">

10. 👁 watched, click at 159,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,429">

11. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,429">

12. 👁 watched, click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 288,23">

13. 👁 watched, 1.7 s after click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 288,23">

14. 👁 watched, click at 289,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 289,27">

15. 👁 watched, click at 159,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,116">

16. 👁 watched, click at 159,229<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,229">

17. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,229">

18. 👁 watched, click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 160,712">

19. after: click at 159,118<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,118">

20. after: click at 136,390<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 136,390">

21. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 159,118">

22. 👁 watched, type “parent@example.com” at 159,290<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, type “parent@example.com” at 159,290">

23. after: click at 159,118<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,118">

24. 👁 watched, 1.1 s after click at 159,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 159,345">

25. 👁 watched, 2.1 s after click at 159,345<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 159,345">

26. 👁 watched, 3.1 s after click at 159,345<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 159,345">

27. 👁 watched, 4.1 s after click at 159,345<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 159,345">

28. after: click at 159,345<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 159,345">

29. after: click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 160,712">

30. after: click at 136,390<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 136,390">

31. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 159,118">

32. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 159,118">

33. 👁 watched, type “parent@example.com” at 159,290<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, type “parent@example.com” at 159,290">

34. after: click at 159,118<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,118">

35. 👁 watched, 0.4 s after click at 159,345<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.4 s after click at 159,345">

36. 👁 watched, 0.7 s after click at 159,345<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.7 s after click at 159,345">

37. 👁 watched, 1 s after click at 159,345<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1 s after click at 159,345">

38. 👁 watched, 1.3 s after click at 159,345<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.3 s after click at 159,345">

39. 👁 watched, 1.6 s after click at 159,345<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 159,345">

40. 👁 watched, 1.9 s after click at 159,345<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.9 s after click at 159,345">

41. 👁 watched, 2.2 s after click at 159,345<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.2 s after click at 159,345">

42. 👁 watched, 2.5 s after click at 159,345<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.5 s after click at 159,345">

43. 👁 watched, 2.8 s after click at 159,345<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.8 s after click at 159,345">

44. 👁 watched, 3.1 s after click at 159,345<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.1 s after click at 159,345">

45. 👁 watched, 3.4 s after click at 159,345<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.4 s after click at 159,345">

46. 👁 watched, 3.7 s after click at 159,345<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.7 s after click at 159,345">

47. 👁 watched, click at 359,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 359,712">

48. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 4.1 s after click at 359,712">

49. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, type “parent@example.com” at 159,588">

50. after: click at 159,345<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 159,345">

51. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 159,643">

52. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 159,643">

53. 👁 watched, click at 160,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 160,712">

54. after: click at 159,643<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 159,643">

55. after: click at 136,390<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 136,390">

56. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 159,118">

57. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.1 s after click at 159,118">

58. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.1 s after click at 159,118">

59. 👁 watched, click at 159,553<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 159,553">

60. 👁 watched, 1.1 s after click at 159,553<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.1 s after click at 159,553">

61. 👁 watched, 2.1 s after click at 159,553<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.1 s after click at 159,553">

62. 👁 watched, 3.1 s after click at 159,553<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.1 s after click at 159,553">

63. 👁 watched, click at 159,429<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 159,429">

64. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 159,429">

65. 👁 watched, click at 288,23<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 288,23">

66. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.2 s after click at 288,23">

67. 👁 watched, click at 289,27<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 289,27">

68. 👁 watched, 0.8 s after click at 289,27<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.8 s after click at 289,27">

69. 👁 watched, click at 159,116<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 159,116">

70. 👁 watched, 0.8 s after click at 159,116<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.8 s after click at 159,116">

71. 👁 watched, click at 159,229<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 159,229">

72. 👁 watched, 0.8 s after click at 159,229<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.8 s after click at 159,229">

73. 👁 watched, click at 160,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, click at 160,712">

74. after: click at 159,118<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 159,118">

75. after: click at 136,390<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 136,390">

76. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after click at 159,118">

77. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.1 s after click at 159,118">

78. 👁 watched, type “parent@example.com” at 159,290<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, type “parent@example.com” at 159,290">

**The screen it ended on**, after: click at 159,118

<img src="final.png" width="512" alt="a link that was used: the final screen">
