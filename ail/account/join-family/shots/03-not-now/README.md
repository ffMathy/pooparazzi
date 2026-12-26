# JoinFamily · not now

✅ **Holds.** After tapping "Not now" on the join screen for parent@example.com's invite, the app showed Home. Settings › Family now lists only "partner@example.com" ("You · Started the family"), with "Only you so far. Invite someone to share the log and the babies."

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
- an account parent@example.com, signed in by email link and agreed to the backup, which sent a family invite by Mail and then signed out
- an account partner@example.com, signed in by email link on the same phone and agreed to the backup, which opened the parent's invite from Mail

**Steps** (54)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, type “parent@example.com” at 159,588">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,643">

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

13. 👁 watched, click at 159,554<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,554">

14. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,554">

15. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,554">

16. 👁 watched, click at 159,429<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,429">

17. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,429">

18. 👁 watched, click at 288,23<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 288,23">

19. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.2 s after click at 288,23">

20. 👁 watched, click at 289,27<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 289,27">

21. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 289,27">

22. 👁 watched, click at 85,290<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 85,290">

23. 👁 watched, 1.1 s after click at 85,290<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 85,290">

24. 👁 watched, click at 159,147<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 159,147">

25. 👁 watched, 1.1 s after click at 159,147<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 159,147">

26. 👁 watched, click at 159,116<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 159,116">

27. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 159,116">

28. 👁 watched, click at 159,229<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,229">

29. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,229">

30. 👁 watched, type “partner@example.com” at 159,331<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, type “partner@example.com” at 159,331">

31. after: click at 136,390<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 136,390">

32. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 159,386">

33. 👁 watched, click at 160,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 160,712">

34. after: click at 159,386<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,386">

35. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 136,390">

36. 👁 watched, 2.1 s after click at 136,390<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 136,390">

37. after: click at 136,390<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 136,390">

38. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 159,118">

39. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 159,118">

40. 👁 watched, click at 159,554<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 159,554">

41. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 159,554">

42. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 159,554">

43. 👁 watched, click at 160,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 160,712">

44. after: click at 159,118<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 159,118">

45. 👁 watched, 0.8 s after click at 136,390<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.8 s after click at 136,390">

46. 👁 watched, 1.5 s after click at 136,390<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.5 s after click at 136,390">

47. after: click at 136,390<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 136,390">

48. 👁 watched, 1.1 s after click at 159,317<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 159,317">

49. 👁 watched, 2.1 s after click at 159,317<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 159,317">

50. 👁 watched, click at 159,322<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 159,322">

51. 👁 watched, 1.1 s after click at 159,322<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 159,322">

52. 👁 watched, click at 289,27<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 289,27">

53. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 289,27">

54. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 159,317

<img src="final.png" width="512" alt="not now: the final screen">
