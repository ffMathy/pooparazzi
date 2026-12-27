# Family · removing a member

✅ **Holds.** In Settings, partner@example.com's row had Remove, spoken "Remove partner@example.com". Tapping it asked "Remove partner@example.com?" with the specified body, Cancel and Remove. After tapping Remove, Family lists only "parent@example.com" ("You · Started the family") with "Only you so far. Invite someone to share the log and the babies."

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
- parent@example.com: an account signed in by email link on a fresh install with backup, which started the family
- an invite to the family, made by parent@example.com and sent to the Mail app
- partner@example.com: a second account signed in on the same phone, which joined the family through that invite and then signed out
- parent@example.com signed in again on the phone through a new email link

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 159,588">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

8. after: click at 159,554<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,554">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,23">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 85,290<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,290">

14. after: click at 159,160<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,160">

15. after: click at 159,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,116">

16. after: wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 1 s">

17. after: click at 159,229<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,229">

18. after: type “partner@example.com” at 159,331<br>
   <img src="step-18.png" width="512" alt="step 18: after: type “partner@example.com” at 159,331">

19. after: click at 159,386<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,386">

20. after: click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,712">

21. after: click at 136,390<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 136,390">

22. after: click at 159,118<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,118">

23. after: click at 159,554<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,554">

24. after: click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 160,712">

25. after: click at 136,390<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 136,390">

26. after: click at 159,323<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,323">

27. after: click at 159,267<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,267">

28. after: click at 159,152<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 159,152">

29. after: wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 1 s">

30. after: click at 289,27<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 289,27">

31. after: click at 159,116<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,116">

32. after: wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: after: wait 1 s">

33. after: click at 159,229<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 159,229">

34. after: type “parent@example.com” at 159,331<br>
   <img src="step-34.png" width="512" alt="step 34: after: type “parent@example.com” at 159,331">

35. after: click at 159,386<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,386">

36. after: click at 160,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 160,712">

37. after: click at 136,390<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 136,390">

38. after: click at 159,118<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 159,118">

39. after: click at 159,554<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 159,554">

40. after: click at 289,27<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 289,27">

41. after: wait 1 s<br>
   <img src="step-41.png" width="512" alt="step 41: after: wait 1 s">

42. after: click at 264,253<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 264,253">

**The screen it ended on**, after: click at 264,160

<img src="final.png" width="512" alt="removing a member: the final screen">
