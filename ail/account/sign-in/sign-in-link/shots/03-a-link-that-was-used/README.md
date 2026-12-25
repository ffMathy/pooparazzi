# SignInLink · a link that was used

✅ **Holds.** After signing in with the emailed link and signing out, opening the same link again showed the Account screen asking "To finish signing in, enter the email address the link was sent to." After typing parent@example.com and tapping "Sign in", it says "That link has expired or was already used. Send a new one." under the Email field.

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
- a new US install with backup on the Firebase emulators
- an account for parent@example.com, signed in with the emailed link, then signed out
- the same sign-in link in Mail, opened a second time after signing out

**Steps** (45)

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

7. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,643">

8. 👁 watched, 3.1 s after click at 159,643<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 159,643">

9. 👁 watched, click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,712">

10. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,712">

11. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,712">

12. after: click at 159,643<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,643">

13. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 136,390">

14. 👁 watched, click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,118">

15. 👁 watched, 1.6 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 159,118">

16. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 159,118">

17. 👁 watched, 4.6 s after click at 159,118<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.6 s after click at 159,118">

18. 👁 watched, click at 159,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 159,554">

19. 👁 watched, 1.6 s after click at 159,554<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 159,554">

20. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 159,554">

21. 👁 watched, 4.6 s after click at 159,554<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.6 s after click at 159,554">

22. 👁 watched, click at 159,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 159,429">

23. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 159,429">

24. 👁 watched, click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 288,23">

25. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 288,23">

26. 👁 watched, click at 289,27<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 289,27">

27. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 289,27">

28. 👁 watched, click at 159,116<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,116">

29. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,116">

30. 👁 watched, click at 159,229<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 159,229">

31. 👁 watched, 1.1 s after click at 159,229<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 159,229">

32. 👁 watched, click at 160,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 160,712">

33. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 160,712">

34. 👁 watched, click at 136,390<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 136,390">

35. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 136,390">

36. 👁 watched, click at 159,118<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 159,118">

37. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 159,118">

38. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 159,118">

39. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 159,118">

40. 👁 watched, type “parent@example.com” at 159,290<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, type “parent@example.com” at 159,290">

41. after: click at 136,390<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 136,390">

42. 👁 watched, 1.6 s after click at 159,345<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 159,345">

43. 👁 watched, 3.1 s after click at 159,345<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 159,345">

44. 👁 watched, 4.6 s after click at 159,345<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.6 s after click at 159,345">

45. 👁 watched, 6.1 s after click at 159,345<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.1 s after click at 159,345">

**The screen it ended on**, after: click at 159,345

<img src="final.png" width="512" alt="a link that was used: the final screen">
