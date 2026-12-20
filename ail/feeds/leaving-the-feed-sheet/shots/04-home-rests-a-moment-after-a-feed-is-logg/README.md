# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** Right after Food was logged (the Lamp read "just now · 5:21 AM · Food"), the tap on Feed at once opened nothing: the watched screens after step 23 stayed on Home. After about a second (three steps of the stepped clock), tapping Feed opened the sheet, which shows "Feed 5:21 AM" with Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Home rests a moment after a feed is logged
Given a feed logged with Food a moment ago
When the parent taps Feed again at once
Then nothing opens
And a second later Feed opens the sheet
```

**Test data**

- a feed logged with Food at 5:21 AM, on the stepped 0.3 s clock

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,576<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,576">

4. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after click at 85,553">

5. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 85,553">

6. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1 s after click at 85,553">

7. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 85,553">

8. 👁 watched, click at 264,322<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 264,322">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 787,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 787,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 85,553">

14. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 85,553">

15. 👁 watched, click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 918,712">

16. after: click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 85,553">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 787,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 787,712">

20. after: click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 918,712">

21. after: click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 918,712">

22. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 85,553">

23. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 85,553">

24. 👁 watched, 1.7 s after click at 85,553<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.7 s after click at 85,553">

25. 👁 watched, click at 85,553<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 85,553">

26. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 85,553">

27. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 85,553">

28. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 85,553">

29. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
