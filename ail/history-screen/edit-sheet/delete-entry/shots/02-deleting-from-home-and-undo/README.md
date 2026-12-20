# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** Tapping Delete in the Lamp's edit sheet opened the receipt "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet". After tapping Undo, the notice "Undone" showed (watched screens 1–4; TalkBack lists "Undone") and the Lamp counts from the feed again: "Last fed 15m, 3:35 AM".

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
- a feed logged from Home with Just the time, set 15 minutes back (3:35 AM), then deleted and restored with Undo

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,518<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,518">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 160,175<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,175">

7. 👁 watched, 0.6 s after click at 262,59<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 262,59">

8. 👁 watched, 1.1 s after click at 262,59<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 262,59">

9. 👁 watched, 1.6 s after click at 262,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 262,59">

10. 👁 watched, click at 160,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,429">

11. after: click at 262,59<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 262,59">

12. after: click at 288,22<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,22">

13. after: click at 363,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 363,712">

14. after: click at 162,180<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 162,180">

15. 👁 watched, 0.6 s after click at 264,59<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 264,59">

16. 👁 watched, 1.1 s after click at 264,59<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 264,59">

17. 👁 watched, 1.6 s after click at 264,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 264,59">

18. 👁 watched, click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 160,429">

19. after: click at 264,59<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 264,59">

20. after: click at 288,22<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 288,22">

21. after: click at 85,553<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 85,553">

22. after: click at 53,371<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 53,371">

23. after: click at 160,641<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,641">

24. after: click at 160,180<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 160,180">

25. 👁 watched, 0.8 s after click at 263,59<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.8 s after click at 263,59">

26. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 263,59">

27. 👁 watched, 2.3 s after click at 263,59<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.3 s after click at 263,59">

28. 👁 watched, click at 263,589<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 263,589">

29. 👁 watched, 0.6 s after click at 263,589<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 263,589">

30. 👁 watched, 1.1 s after click at 263,589<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 263,589">

31. 👁 watched, 1.6 s after click at 263,589<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 263,589">

32. 👁 watched, 2.1 s after click at 263,589<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 263,589">

33. 👁 watched, 2.6 s after click at 263,589<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after click at 263,589">

34. 👁 watched, 3.1 s after click at 263,589<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 263,589">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
