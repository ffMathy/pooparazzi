# WatchLogged · undo takes a watch log back

✅ **Holds.** After tapping Undo on the food feed's Logged (once Undo was live), Undone read "Undone". With the app's clock stepped 0.85 s at a time, it still showed after the first step and closed on the next, about a second and a half later: Main is back and the Feed row reads "No feeds yet".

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

- a watch reset with New watch, with no feeds or diapers
- a food feed logged on the watch at the time now, then taken back with Undo

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 227,484">

5. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. 👁 watched, 0.4 s after click at 240,510<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 240,510">

8. 👁 watched, 0.7 s after click at 240,510<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 240,510">

9. 👁 watched, 1 s after click at 240,510<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1 s after click at 240,510">

10. 👁 watched, 1.3 s after click at 240,510<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.3 s after click at 240,510">

11. 👁 watched, 1.6 s after click at 240,510<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 240,510">

12. 👁 watched, 1.9 s after click at 240,510<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.9 s after click at 240,510">

13. 👁 watched, 2.2 s after click at 240,510<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.2 s after click at 240,510">

14. 👁 watched, 2.5 s after click at 240,510<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.5 s after click at 240,510">

15. 👁 watched, 2.8 s after click at 240,510<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.8 s after click at 240,510">

16. 👁 watched, 3.1 s after click at 240,510<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 240,510">

17. after: click at 240,510<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 240,510">

18. after: click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 572,712">

19. after: click at 841,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 841,712">

20. after: click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,271">

21. after: click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,484">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. 👁 watched, 0.4 s after click at 240,510<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.4 s after click at 240,510">

24. 👁 watched, 0.7 s after click at 240,510<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.7 s after click at 240,510">

25. 👁 watched, 1 s after click at 240,510<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1 s after click at 240,510">

26. 👁 watched, 1.3 s after click at 240,510<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.3 s after click at 240,510">

27. 👁 watched, 1.6 s after click at 240,510<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 240,510">

28. 👁 watched, 1.9 s after click at 240,510<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.9 s after click at 240,510">

29. 👁 watched, 2.2 s after click at 240,510<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after click at 240,510">

30. 👁 watched, 2.5 s after click at 240,510<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after click at 240,510">

31. 👁 watched, 2.8 s after click at 240,510<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.8 s after click at 240,510">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.4 s after click at 950,712">

34. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.7 s after click at 950,712">

35. 👁 watched, 1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1 s after click at 950,712">

36. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.3 s after click at 950,712">

37. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 240,510

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
