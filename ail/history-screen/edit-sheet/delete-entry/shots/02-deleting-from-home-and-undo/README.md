# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** Tapping Delete in the Lamp's edit sheet showed the receipt "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet" (seen on the screens watched after the Delete). Tapping Undo then showed the notice "Undone" for about two seconds (watched screens 1–5), before it gave way to the Today row. The Lamp again reads "Last fed 15m, 6:36 AM"; the screen reader reads "Last feed, 15 minutes ago, at 6:36 AM".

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
- a feed logged with Just the time at 6:36 AM (15 minutes before the phone's 6:50 clock), on a fresh US install

**Steps** (29)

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

6. after: click at 160,175<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,175">

7. after: click at 263,59<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 263,59">

8. after: click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,429">

9. after: click at 288,22<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,22">

10. after: click at 363,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 363,712">

11. after: click at 160,175<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,175">

12. after: click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,59">

13. after: click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,429">

14. after: click at 288,22<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,22">

15. after: click at 85,553<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 85,553">

16. after: click at 52,371<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 52,371">

17. after: click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,641">

18. after: click at 160,175<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,175">

19. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 263,59">

20. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 263,59">

21. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 263,59">

22. 👁 watched, click at 263,589<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 263,589">

23. 👁 watched, 0.5 s after click at 263,589<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.5 s after click at 263,589">

24. 👁 watched, 0.9 s after click at 263,589<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.9 s after click at 263,589">

25. 👁 watched, 1.3 s after click at 263,589<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.3 s after click at 263,589">

26. 👁 watched, 1.7 s after click at 263,589<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.7 s after click at 263,589">

27. 👁 watched, 2.1 s after click at 263,589<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 263,589">

28. 👁 watched, 2.5 s after click at 263,589<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.5 s after click at 263,589">

29. 👁 watched, 2.9 s after click at 263,589<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.9 s after click at 263,589">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
