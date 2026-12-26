# SignInLink · a link that was used

✅ **Holds.** After signing in with the link and signing out, reopening the same link showed the Account screen asking "To finish signing in, enter the email address the link was sent to." After typing parent@example.com and tapping "Sign in", it says "That link has expired or was already used. Send a new one." under the Email field.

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
- a new install (US, with backup) that asked for a sign-in link to parent@example.com
- an account for parent@example.com, signed in with that link, consent agreed, then signed out
- the same, already used link opened again from Mail

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “parent@example.com” at 159,588">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 159,643">

6. 👁 watched, click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,712">

7. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,712">

8. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,712">

9. after: click at 159,643<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,643">

10. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 136,390">

11. 👁 watched, click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,118">

12. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,118">

13. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 159,118">

14. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 159,118">

15. 👁 watched, click at 159,554<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,554">

16. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,554">

17. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,554">

18. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 159,554">

19. 👁 watched, click at 159,429<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 159,429">

20. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 159,429">

21. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 159,429">

22. 👁 watched, click at 288,23<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 288,23">

23. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 288,23">

24. 👁 watched, click at 289,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 289,27">

25. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 289,27">

26. 👁 watched, click at 159,116<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 159,116">

27. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 159,116">

28. 👁 watched, click at 159,229<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,229">

29. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,229">

30. 👁 watched, click at 160,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 160,712">

31. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 160,712">

32. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 160,712">

33. after: click at 136,390<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 136,390">

34. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 136,390">

35. 👁 watched, click at 159,118<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 159,118">

36. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 159,118">

37. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 159,118">

38. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 159,118">

39. 👁 watched, type “parent@example.com” at 159,290<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, type “parent@example.com” at 159,290">

40. after: click at 136,390<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 136,390">

41. 👁 watched, 1.1 s after click at 159,345<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 159,345">

42. 👁 watched, 2.1 s after click at 159,345<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 159,345">

43. 👁 watched, 3.1 s after click at 159,345<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 159,345">

44. 👁 watched, 4.1 s after click at 159,345<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.1 s after click at 159,345">

45. 👁 watched, 5.1 s after click at 159,345<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 5.1 s after click at 159,345">

**The screen it ended on**, after: click at 159,345

<img src="final.png" width="512" alt="a link that was used: the final screen">
