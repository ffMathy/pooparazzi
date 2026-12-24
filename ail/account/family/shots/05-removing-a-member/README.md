# Family · removing a member

✅ **Holds.** Signed in again as parent@example.com, Settings showed partner@example.com's row with Remove, spoken "Remove partner@example.com". Tapping it asked "Remove partner@example.com?" with the specified body, Cancel and Remove. After Remove, Family lists only "parent@example.com" ("You · Started the family") with "Only you so far. Invite someone to share the log and the babies."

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
- parent@example.com, signed up by email link, who started the family
- an invite link made by parent@example.com and sent by Mail
- partner@example.com, signed up by email link on the same phone, who joined the family with that invite and signed out
- parent@example.com signed in again on the phone by a new email link

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 159,588">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 166,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 166,390">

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

12. after: click at 85,290<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 85,290">

13. after: click at 159,147<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,147">

14. after: click at 159,116<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,116">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: click at 159,229<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,229">

17. after: type “partner@example.com” at 159,331<br>
   <img src="step-17.png" width="512" alt="step 17: after: type “partner@example.com” at 159,331">

18. after: click at 159,386<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,386">

19. after: click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 160,712">

20. after: click at 166,390<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 166,390">

21. after: click at 159,118<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,118">

22. after: click at 159,554<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,554">

23. after: click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,712">

24. after: click at 166,390<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 166,390">

25. after: click at 159,118<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,118">

26. after: click at 159,267<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,267">

27. after: click at 159,152<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,152">

28. after: wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1 s">

29. after: click at 289,27<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 289,27">

30. after: click at 159,116<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,116">

31. after: wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 1 s">

32. after: click at 159,229<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 159,229">

33. after: type “parent@example.com” at 159,331<br>
   <img src="step-33.png" width="512" alt="step 33: after: type “parent@example.com” at 159,331">

34. after: click at 159,386<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,386">

35. after: click at 160,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 160,712">

36. after: click at 166,390<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 166,390">

37. after: click at 159,118<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 159,118">

38. after: click at 159,554<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 159,554">

39. after: click at 289,27<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 289,27">

40. after: scroll down at 600,120<br>
   <img src="step-40.png" width="512" alt="step 40: after: scroll down at 600,120">

41. after: scroll up at 600,120<br>
   <img src="step-41.png" width="512" alt="step 41: after: scroll up at 600,120">

42. after: click at 264,253<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 264,253">

**The screen it ended on**, after: click at 264,160

<img src="final.png" width="512" alt="removing a member: the final screen">
