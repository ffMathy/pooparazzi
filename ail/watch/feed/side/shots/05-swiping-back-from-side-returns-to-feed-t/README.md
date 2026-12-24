# WatchSide · swiping back from side returns to feed type

✅ **Holds.** From Side, the first swipe right (the harness's Back, which it describes as a swipe right) brought Feed type back with no Logged screen. The second returned to Main, whose Feed row still reads "No feeds yet" (spoken "Feed. No feeds yet"), so nothing was logged. A mouse drag across Side did nothing, so Back was used for both swipes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from side returns to feed type
Given Side, opened just now
When the parent swipes right
Then Feed type is back, and nothing is logged
And a second swipe right returns to Main, its Feed row still reading "No feeds yet"
```

**Test data**

- phone and watch reset with the phone's "New: US", so no feeds were logged
- a breast feed begun on the watch at 11:05 PM (Feed, then Breast) and left unsaved

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 912,712">

6. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 912,712">

7. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 912,712">

8. 👁 watched, 3.1 s after click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 912,712">

9. 👁 watched, click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 227,271">

10. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,271">

11. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,271">

12. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,271">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. 👁 watched, 0.6 s after click at 227,264<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,264">

15. 👁 watched, 1.1 s after click at 227,264<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,264">

16. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,264">

17. after: click at 227,264<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,264">

18. 👁 watched, 0.6 s after drag from 50,345 to 430,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after drag from 50,345 to 430,345">

19. 👁 watched, 1.1 s after drag from 50,345 to 430,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after drag from 50,345 to 430,345">

20. 👁 watched, click at 75,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 75,712">

21. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 75,712">

22. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 75,712">

23. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 75,712">

24. after: drag from 50,345 to 430,345<br>
   <img src="step-24.png" width="512" alt="step 24: after: drag from 50,345 to 430,345">

25. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 75,712">

26. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 75,712">

27. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from side returns to feed type: the final screen">
