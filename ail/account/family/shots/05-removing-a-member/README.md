# Family · removing a member

✅ **Holds.** In the parent's Settings, partner@example.com's row had Remove, spoken "Remove partner@example.com". Tapping it asked "Remove partner@example.com?" with "They'll stop seeing the family's log from now on. What's already on their phone stays there.", Cancel and Remove. After tapping Remove, Family lists only "parent@example.com" ("You · Started the family") with "Only you so far. Invite someone to share the log and the babies."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing a member
Given a family of two that parent@example.com started, the parent signed in again on the phone
When the parent opens Settings
Then partner@example.com's row has Remove, spoken "Remove partner@example.com"
When the parent taps Remove
Then it asks "Remove partner@example.com?" with "They'll stop seeing the family's log from now on. What's already on their phone stays there.", Cancel and Remove
When the parent taps Remove
Then Family lists only "parent@example.com" with "Only you so far. Invite someone to share the log and the babies."
```

**Test data**

- typed “parent@example.com”
- typed “partner@example.com”
- parent@example.com signed in by email link, starting the family, and made an invite sent by Mail
- partner@example.com signed in on the same phone after the parent signed out, and joined the family through the invite
- parent@example.com signed in again on the phone after the partner signed out

**Steps** (72)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “parent@example.com” at 159,588">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 159,643<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,643">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 136,390<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 136,390">

8. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,118">

9. 👁 watched, click at 159,554<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,554">

10. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,554">

11. 👁 watched, click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,429">

12. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 159,429">

13. 👁 watched, click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 288,23">

14. 👁 watched, 1.7 s after click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.7 s after click at 288,23">

15. 👁 watched, click at 289,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 289,27">

16. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 289,27">

17. 👁 watched, click at 85,290<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 85,290">

18. 👁 watched, 1.1 s after click at 85,290<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 85,290">

19. 👁 watched, 2.1 s after click at 85,290<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 85,290">

20. 👁 watched, click at 159,147<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 159,147">

21. 👁 watched, 1.1 s after click at 159,147<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 159,147">

22. 👁 watched, click at 159,116<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 159,116">

23. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 159,116">

24. 👁 watched, click at 159,229<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 159,229">

25. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 159,229">

26. 👁 watched, type “partner@example.com” at 159,331<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, type “partner@example.com” at 159,331">

27. after: click at 159,118<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,118">

28. 👁 watched, 1.6 s after click at 159,386<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 159,386">

29. 👁 watched, click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 160,712">

30. after: click at 159,386<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,386">

31. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 136,390">

32. 👁 watched, click at 159,118<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 159,118">

33. 👁 watched, 1.6 s after click at 159,118<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 159,118">

34. 👁 watched, click at 159,554<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 159,554">

35. 👁 watched, 1.6 s after click at 159,554<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 159,554">

36. 👁 watched, click at 160,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 160,712">

37. after: click at 136,390<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 136,390">

38. 👁 watched, 0.8 s after click at 136,390<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.8 s after click at 136,390">

39. 👁 watched, 1.6 s after click at 136,390<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 136,390">

40. after: click at 136,390<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 136,390">

41. 👁 watched, 1.1 s after click at 159,317<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 159,317">

42. 👁 watched, 2.1 s after click at 159,317<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 159,317">

43. 👁 watched, click at 159,267<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 159,267">

44. 👁 watched, 1.1 s after click at 159,267<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 159,267">

45. 👁 watched, 2.1 s after click at 159,267<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 159,267">

46. 👁 watched, click at 159,152<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 159,152">

47. 👁 watched, 1.2 s after click at 159,152<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.2 s after click at 159,152">

48. 👁 watched, click at 289,27<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 289,27">

49. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 289,27">

50. 👁 watched, click at 159,116<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 159,116">

51. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 159,116">

52. 👁 watched, click at 159,229<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 159,229">

53. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 159,229">

54. 👁 watched, type “parent@example.com” at 159,331<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, type “parent@example.com” at 159,331">

55. after: click at 159,317<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 159,317">

56. 👁 watched, 1.6 s after click at 159,386<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.6 s after click at 159,386">

57. 👁 watched, click at 160,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 160,712">

58. after: click at 159,386<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 159,386">

59. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 136,390">

60. 👁 watched, 2.1 s after click at 136,390<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 136,390">

61. after: click at 136,390<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 136,390">

62. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.1 s after click at 159,118">

63. 👁 watched, click at 159,554<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 159,554">

64. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.1 s after click at 159,554">

65. 👁 watched, click at 289,27<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 289,27">

66. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.1 s after click at 289,27">

67. 👁 watched, click at 264,254<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 264,254">

68. 👁 watched, 1.1 s after click at 264,254<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 264,254">

69. 👁 watched, click at 264,160<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 264,160">

70. 👁 watched, 1.3 s after click at 264,160<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.3 s after click at 264,160">

71. 👁 watched, 2.3 s after click at 264,160<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 2.3 s after click at 264,160">

72. 👁 watched, 3.1 s after click at 264,160<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 3.1 s after click at 264,160">

**The screen it ended on**, after: click at 159,118

<img src="final.png" width="512" alt="removing a member: the final screen">
