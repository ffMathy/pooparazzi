# JoinFamily · not now

✅ **Holds.** From the join screen asking "Join parent@example.com's family?", tapping "Not now" once led to Home. Settings › Family then lists only "partner@example.com" ("You · Started the family"), followed by "Only you so far. Invite someone to share the log and the babies."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: not now
Given the join screen for parent@example.com's invite
When the partner taps "Not now"
Then Home, and Settings › Family still lists only "partner@example.com"
```

**Test data**

- typed “parent@example.com”
- typed “partner@example.com”
- an account parent@example.com, signed in by email link with the backup agreed, then signed out
- a family invite from parent@example.com, sent by Mail
- an account partner@example.com, signed in by email link with the backup agreed

**Steps** (62)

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

8. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,712">

9. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,712">

10. after: click at 159,643<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,643">

11. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 136,390">

12. 👁 watched, click at 159,118<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,118">

13. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,118">

14. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,118">

15. 👁 watched, click at 159,554<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,554">

16. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,554">

17. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,554">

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

47. 👁 watched, click at 159,554<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 159,554">

48. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 159,554">

49. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 159,554">

50. 👁 watched, click at 160,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 160,712">

51. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 160,712">

52. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 160,712">

53. after: click at 159,118<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 159,118">

54. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 136,390">

55. 👁 watched, click at 159,316<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 159,316">

56. 👁 watched, 1.1 s after click at 159,316<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 159,316">

57. 👁 watched, 2.1 s after click at 159,316<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.1 s after click at 159,316">

58. 👁 watched, click at 159,323<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 159,323">

59. 👁 watched, 1.1 s after click at 159,323<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 159,323">

60. 👁 watched, click at 289,27<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 289,27">

61. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 289,27">

62. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="not now: the final screen">
