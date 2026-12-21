# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** Right after Food was logged (Lamp: "Last fed just now, 2:22 PM · Food"), tapping Feed at once opened nothing and Home stayed as it was. Tapping Feed again a moment later opened the Feed sheet ("Feed 2:22 PM" with Breast, Bottle, Food, Just the time), shown from 0.9 s after the tap.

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

- two Food feeds logged today at 2:22 PM through the Feed sheet (one from an earlier try)

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. after: click at 918,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 918,712">

5. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after click at 85,553">

6. 👁 watched, 0.8 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.8 s after click at 85,553">

7. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 85,553">

8. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 85,553">

9. 👁 watched, click at 787,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 787,712">

10. after: click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 85,553">

11. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 85,553">

12. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 85,553">

13. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 85,553">

14. 👁 watched, click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 918,712">

15. after: click at 85,553<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 85,553">

16. 👁 watched, 0.5 s after click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.5 s after click at 85,553">

17. 👁 watched, 0.8 s after click at 85,553<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.8 s after click at 85,553">

18. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 85,553">

19. 👁 watched, 1.4 s after click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.4 s after click at 85,553">

20. 👁 watched, 1.7 s after click at 85,553<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.7 s after click at 85,553">

21. after: click at 85,553<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 85,553">

22. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 85,553">

23. 👁 watched, 0.9 s after click at 85,553<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.9 s after click at 85,553">

24. 👁 watched, 1.4 s after click at 85,553<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.4 s after click at 85,553">

25. 👁 watched, 1.7 s after click at 85,553<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.7 s after click at 85,553">

26. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
