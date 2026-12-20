# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** Tapping Delete in the feed's edit sheet, opened from the Lamp, brought up the receipt "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet". Tapping Undo then showed the notice "Undone" in the bottom area for about two seconds (watched screens 1–4), and the Lamp again reads "Last fed 16 m, 6:14 AM". The screen reader lists "Last feed, 16 minutes ago, at 6:14 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from Home, and Undo
Given a feed logged 15 minutes ago with Just the time, its edit sheet open from the Lamp
When the parent taps Delete
Then the receipt reads "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp reads "No feeds yet"
And tapping Undo shows the notice "Undone" and the Lamp counts from the feed again
```

**Test data**

- typed “feed 15m”
- a feed logged with Just the time at 6:14 AM, 15 minutes before the phone's 6:29 AM

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 160,131<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,131">

7. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 263,59">

8. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 263,59">

9. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 263,59">

10. 👁 watched, click at 160,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,429">

11. after: click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 263,59">

12. after: click at 288,22<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,22">

13. after: click at 363,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 363,712">

14. after: click at 160,131<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,131">

15. 👁 watched, 0.6 s after click at 263,61<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 263,61">

16. 👁 watched, 1.1 s after click at 263,61<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 263,61">

17. 👁 watched, 1.6 s after click at 263,61<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 263,61">

18. 👁 watched, click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 160,429">

19. after: click at 263,61<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 263,61">

20. after: click at 288,22<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 288,22">

21. after: click at 363,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 363,712">

22. after: click at 160,131<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,131">

23. 👁 watched, 0.8 s after click at 263,59<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.8 s after click at 263,59">

24. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 263,59">

25. 👁 watched, 2.3 s after click at 263,59<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.3 s after click at 263,59">

26. 👁 watched, click at 160,429<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 160,429">

27. after: click at 263,59<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 263,59">

28. after: click at 288,22<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 288,22">

29. after: click at 85,553<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 85,553">

30. after: click at 52,371<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 52,371">

31. after: wait 2 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 2 s">

32. after: click at 160,131<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 160,131">

33. 👁 watched, 0.8 s after click at 263,59<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.8 s after click at 263,59">

34. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 263,59">

35. 👁 watched, 2.3 s after click at 263,59<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.3 s after click at 263,59">

36. 👁 watched, click at 264,588<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 264,588">

37. 👁 watched, 0.6 s after click at 264,588<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 264,588">

38. 👁 watched, 1.1 s after click at 264,588<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 264,588">

39. 👁 watched, 1.6 s after click at 264,588<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 264,588">

40. 👁 watched, 2.1 s after click at 264,588<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 264,588">

41. 👁 watched, 2.6 s after click at 264,588<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.6 s after click at 264,588">

42. 👁 watched, 3.1 s after click at 264,588<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 264,588">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
