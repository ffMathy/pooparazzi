# FeedWhileAsleep · a feed seconds after the sleep began cancels it

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 53,591<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 53,591">

4. after: click at 124,591<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,591">

5. after: click at 124,591<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,591">

6. after: click at 382,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 382,712">

7. after: click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,429">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. after: click at 63,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 63,647">

11. after: click at 52,234<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 52,234">

12. after: click at 124,234<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 124,234">

13. after: click at 124,234<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 124,234">

14. after: click at 124,234<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 124,234">

15. after: click at 124,234<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 124,234">

16. after: click at 233,614<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,614">

17. after: click at 85,552<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 85,552">

18. after: wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 1 s">

19. after: click at 265,298<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 265,298">

20. after: click at 85,552<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 85,552">

21. after: click at 52,347<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 52,347">

22. after: click at 265,298<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 265,298">

23. after: click at 85,552<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 85,552">

24. after: click at 265,298<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 265,298">

25. after: click at 776,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 776,712">

26. after: wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 1 s">

27. after: click at 195,234<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 195,234">

28. after: click at 195,234<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 195,234">

29. after: click at 124,234<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 124,234">

30. after: click at 195,234<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 195,234">

31. after: wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 1 s">

32. after: click at 85,552<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 85,552">

33. after: click at 52,347<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 52,347">

34. after: wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 1 s">

35. after: click at 63,647<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 63,647">

36. after: click at 52,234<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 52,234">

37. after: click at 382,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 382,712">

38. after: click at 159,429<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 159,429">

39. after: click at 288,23<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 288,23">

40. after: click at 776,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 776,712">

41. after: wait 1 s<br>
   <img src="step-41.png" width="512" alt="step 41: after: wait 1 s">

42. after: click at 63,647<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 63,647">

**The screen it ended on**, after: click at 53,234

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
