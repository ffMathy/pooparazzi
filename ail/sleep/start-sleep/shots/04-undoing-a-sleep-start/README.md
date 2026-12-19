# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo on the Sleep started receipt, the receipt closed and the notice "Undone" showed in place of Today, as seen in the earlier steps. The sleep button reads "Start sleep" again. After about 2 s of stepped app time (seven 0.3 s steps) the notice is gone and the Today card shows again (0 feeds, 0 pee, 0 poop, &lt;1m sleep).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a sleep start
Given the receipt of a sleep started now
When the parent taps Undo
Then the receipt closes and the notice reads "Undone"
And the sleep button reads "Start sleep" again
And two seconds later the notice is gone
```

**Test data**

- a sleep started now from Home and then undone

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.6 s after click at 263,589<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 263,589">

7. 👁 watched, 1.1 s after click at 263,589<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 263,589">

8. 👁 watched, 1.6 s after click at 263,589<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 263,589">

9. 👁 watched, 2.1 s after click at 263,589<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 263,589">

10. 👁 watched, 2.6 s after click at 263,589<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 263,589">

11. 👁 watched, click at 263,539<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 263,539">

12. 👁 watched, 0.6 s after click at 263,539<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 263,539">

13. 👁 watched, 1.1 s after click at 263,539<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 263,539">

14. 👁 watched, 1.6 s after click at 263,539<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 263,539">

15. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 263,539">

16. 👁 watched, 2.6 s after click at 263,539<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 263,539">

17. 👁 watched, 3.1 s after click at 263,539<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 263,539">

18. 👁 watched, click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 918,712">

19. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 918,712">

20. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 918,712">

21. 👁 watched, click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 918,712">

22. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 918,712">

23. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 918,712">

24. 👁 watched, click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 918,712">

25. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 918,712">

26. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 918,712">

27. 👁 watched, click at 918,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 918,712">

28. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 918,712">

29. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 918,712">

30. 👁 watched, click at 918,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 918,712">

31. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 918,712">

32. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 918,712">

33. 👁 watched, click at 918,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 918,712">

34. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 918,712">

35. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 918,712">

36. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.7 s after click at 918,712">

**The screen it ended on**, after: click at 263,589

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
