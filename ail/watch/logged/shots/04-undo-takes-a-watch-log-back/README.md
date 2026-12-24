# WatchLogged · undo takes a watch log back

✅ **Holds.** Tapping Undo on the food feed's Logged, once Undo was enabled after its first second, showed Undone reading "Undone". After the clock was stepped on by its 1.5 s (0.85 s steps), Main was back with the Feed row reading "No feeds yet" (spoken "Feed. No feeds yet").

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
- a food feed logged on the watch at 11:35 PM, then undone

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. 👁 watched, 0.4 s after click at 228,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after click at 228,508">

6. 👁 watched, 0.7 s after click at 228,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 228,508">

7. 👁 watched, 1 s after click at 228,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 228,508">

8. 👁 watched, 1.3 s after click at 228,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 228,508">

9. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 228,508">

10. 👁 watched, 1.9 s after click at 228,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.9 s after click at 228,508">

11. 👁 watched, 2.2 s after click at 228,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 228,508">

12. 👁 watched, 2.5 s after click at 228,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.5 s after click at 228,508">

13. 👁 watched, 2.8 s after click at 228,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.8 s after click at 228,508">

14. 👁 watched, 3.1 s after click at 228,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 228,508">

15. after: click at 228,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 228,508">

16. after: click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 840,712">

17. after: click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 572,712">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. after: click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 952,712">

22. 👁 watched, 0.4 s after click at 228,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.4 s after click at 228,508">

23. 👁 watched, 0.7 s after click at 228,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.7 s after click at 228,508">

24. 👁 watched, 1 s after click at 228,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1 s after click at 228,508">

25. 👁 watched, 1.3 s after click at 228,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.3 s after click at 228,508">

26. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 228,508">

27. 👁 watched, 1.9 s after click at 228,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.9 s after click at 228,508">

28. 👁 watched, 2.2 s after click at 228,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.2 s after click at 228,508">

29. 👁 watched, 2.5 s after click at 228,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.5 s after click at 228,508">

30. 👁 watched, 2.8 s after click at 228,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.8 s after click at 228,508">

31. 👁 watched, click at 952,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 952,712">

32. 👁 watched, 0.4 s after click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.4 s after click at 952,712">

33. 👁 watched, 0.7 s after click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.7 s after click at 952,712">

34. 👁 watched, 1 s after click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1 s after click at 952,712">

35. 👁 watched, 1.3 s after click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.3 s after click at 952,712">

36. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 952,712">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
