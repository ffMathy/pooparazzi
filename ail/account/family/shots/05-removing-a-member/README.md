# Family · removing a member

✅ **Holds.** In the parent's Settings, partner@example.com's row had Remove, spoken "Remove partner@example.com". Tapping it asked "Remove partner@example.com?" with the specified text, Cancel and Remove. After tapping Remove, Family lists only "parent@example.com" ("You · Started the family") with "Only you so far. Invite someone to share the log and the babies."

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
- parent@example.com signed in with backup on a fresh install and started the family
- an invite link from parent@example.com, shared to Mail
- partner@example.com signed in on the same phone and joined the family through the invite link, then signed out
- parent@example.com signed in again on the phone

**Steps** (99)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “parent@example.com” at 159,588">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,643">

6. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 159,643">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. after: click at 159,643<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,643">

9. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 136,390">

10. 👁 watched, click at 159,118<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,118">

11. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,118">

12. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,118">

13. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 159,118">

14. 👁 watched, click at 159,554<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,554">

15. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,554">

16. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 159,554">

17. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 159,554">

18. 👁 watched, click at 159,429<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 159,429">

19. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,429">

20. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 159,429">

21. 👁 watched, click at 288,23<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 288,23">

22. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.2 s after click at 288,23">

23. 👁 watched, click at 289,27<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 289,27">

24. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 289,27">

25. 👁 watched, click at 85,290<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 85,290">

26. 👁 watched, 1.1 s after click at 85,290<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 85,290">

27. 👁 watched, 2.1 s after click at 85,290<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 85,290">

28. 👁 watched, click at 159,147<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,147">

29. 👁 watched, 1.1 s after click at 159,147<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,147">

30. 👁 watched, click at 159,116<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 159,116">

31. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 159,116">

32. 👁 watched, click at 159,229<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 159,229">

33. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 159,229">

34. 👁 watched, type “partner@example.com” at 159,331<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, type “partner@example.com” at 159,331">

35. after: click at 136,390<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 136,390">

36. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 159,386">

37. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 159,386">

38. 👁 watched, click at 160,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 160,712">

39. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 160,712">

40. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 160,712">

41. after: click at 159,386<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 159,386">

42. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 136,390">

43. 👁 watched, 2.1 s after click at 136,390<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 136,390">

44. after: click at 136,390<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 136,390">

45. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 159,118">

46. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 159,118">

47. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.1 s after click at 159,118">

48. 👁 watched, click at 159,554<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 159,554">

49. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 159,554">

50. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after click at 159,554">

51. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 3.1 s after click at 159,554">

52. 👁 watched, click at 160,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 160,712">

53. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 160,712">

54. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 160,712">

55. after: click at 159,118<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 159,118">

56. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 136,390">

57. 👁 watched, 2.1 s after click at 136,390<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.1 s after click at 136,390">

58. after: click at 136,390<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 136,390">

59. 👁 watched, 1.1 s after click at 159,317<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 159,317">

60. 👁 watched, 2.1 s after click at 159,317<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 159,317">

61. 👁 watched, 3.1 s after click at 159,317<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after click at 159,317">

62. 👁 watched, click at 159,267<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 159,267">

63. 👁 watched, 1.1 s after click at 159,267<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 159,267">

64. 👁 watched, 2.1 s after click at 159,267<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.1 s after click at 159,267">

65. 👁 watched, 3.1 s after click at 159,267<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.1 s after click at 159,267">

66. 👁 watched, click at 159,152<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 159,152">

67. 👁 watched, 1.2 s after click at 159,152<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.2 s after click at 159,152">

68. 👁 watched, click at 289,27<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 289,27">

69. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 289,27">

70. 👁 watched, click at 159,116<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 159,116">

71. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 159,116">

72. 👁 watched, click at 159,229<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 159,229">

73. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 159,229">

74. 👁 watched, type “parent@example.com” at 159,331<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, type “parent@example.com” at 159,331">

75. after: click at 159,317<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 159,317">

76. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after click at 159,386">

77. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.1 s after click at 159,386">

78. 👁 watched, click at 160,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 160,712">

79. 👁 watched, 0.8 s after click at 160,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.8 s after click at 160,712">

80. 👁 watched, 1.5 s after click at 160,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1.5 s after click at 160,712">

81. after: click at 159,386<br>
   <img src="step-81.png" width="512" alt="step 81: after: click at 159,386">

82. 👁 watched, 0.8 s after click at 136,390<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.8 s after click at 136,390">

83. 👁 watched, 1.5 s after click at 136,390<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 1.5 s after click at 136,390">

84. after: click at 136,390<br>
   <img src="step-84.png" width="512" alt="step 84: after: click at 136,390">

85. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 159,118">

86. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 2.1 s after click at 159,118">

87. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 3.1 s after click at 159,118">

88. 👁 watched, click at 159,554<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, click at 159,554">

89. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 1.1 s after click at 159,554">

90. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 2.1 s after click at 159,554">

91. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 3.1 s after click at 159,554">

92. 👁 watched, click at 289,27<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, click at 289,27">

93. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 1.1 s after click at 289,27">

94. 👁 watched, click at 264,254<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, click at 264,254">

95. 👁 watched, 1.1 s after click at 264,254<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 1.1 s after click at 264,254">

96. 👁 watched, click at 264,160<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, click at 264,160">

97. 👁 watched, 1.1 s after click at 264,160<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.1 s after click at 264,160">

98. 👁 watched, 2.1 s after click at 264,160<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 2.1 s after click at 264,160">

99. 👁 watched, 3.1 s after click at 264,160<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 3.1 s after click at 264,160">

**The screen it ended on**, after: click at 159,118

<img src="final.png" width="512" alt="removing a member: the final screen">
