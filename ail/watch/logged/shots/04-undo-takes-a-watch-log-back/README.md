# WatchLogged · undo takes a watch log back

✅ **Holds.** After tapping Undo on the food feed's Logged (past its first second, Undo enabled), Undone showed the undo icon and read "Undone". After stepping the app clock on (0.85 s a step, consistent with about a second and a half), Main came back by itself with the Feed row reading "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undo takes a watch log back
Given Logged for a food feed, after its first second
When the parent taps Undo
Then Undone reads "Undone"
And a second and a half later Main is back, the Feed row reading "No feeds yet"
```

**Test data**

- a new watch with no logs
- a food feed logged on the watch, then taken back with Undo

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,484">

5. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,484">

6. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 841,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.5 s">

16. after: wait 0.5 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.5 s">

17. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.4 s after click at 950,712">

18. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.7 s after click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.4 s after click at 227,508">

21. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 227,508">

22. 👁 watched, 1 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1 s after click at 227,508">

23. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after click at 227,508">

24. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,508">

25. 👁 watched, 1.9 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.9 s after click at 227,508">

26. 👁 watched, 2.2 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.2 s after click at 227,508">

27. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.5 s after click at 227,508">

28. 👁 watched, 2.7 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.7 s after click at 227,508">

29. 👁 watched, click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 950,712">

30. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.4 s after click at 950,712">

31. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.7 s after click at 950,712">

32. 👁 watched, 1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1 s after click at 950,712">

33. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.3 s after click at 950,712">

34. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
