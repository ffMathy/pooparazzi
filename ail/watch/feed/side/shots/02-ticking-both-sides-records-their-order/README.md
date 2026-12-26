# WatchSide · ticking both sides records their order

✅ **Holds.** Left was ticked first and read "Left, first", then Right read "Right, second"; the order line read "Left → Right", spoken "Left then right". After Save, Logged showed "Breast at 1:39 AM" (the time of the Feed tap) over "Left → Right", spoken "Left then right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking both sides records their order
Given Side, opened just now
When the parent ticks Left and then Right
Then Left is ticked first, spoken "Left, first", and Right second, spoken "Right, second"
And the order line reads "Left → Right", spoken "Left then right"
And Save shows Logged "Breast at" the time of the Feed tap over "Left → Right", spoken "Left then right"
```

**Test data**

- a breast feed at 1:39 AM, left then right, logged on the watch

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 76,712">

3. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 76,712">

4. 👁 watched, click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,271">

5. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,271">

6. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,271">

7. 👁 watched, click at 227,264<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 227,264">

8. 👁 watched, 0.6 s after click at 227,264<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,264">

9. 👁 watched, 1.1 s after click at 227,264<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,264">

10. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,264">

11. after: click at 76,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 76,712">

12. 👁 watched, 0.6 s after click at 227,276<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,276">

13. 👁 watched, 1.1 s after click at 227,276<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,276">

14. after: click at 227,276<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,276">

15. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,376">

16. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,376">

17. after: click at 227,376<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,376">

18. after: scroll down at 227,330<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 227,330">

19. 👁 watched, 0.4 s after click at 227,500<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.4 s after click at 227,500">

20. 👁 watched, 0.7 s after click at 227,500<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 227,500">

21. 👁 watched, 1 s after click at 227,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1 s after click at 227,500">

22. 👁 watched, 1.3 s after click at 227,500<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after click at 227,500">

23. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 227,500">

24. 👁 watched, 1.9 s after click at 227,500<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.9 s after click at 227,500">

25. 👁 watched, 2.2 s after click at 227,500<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.2 s after click at 227,500">

26. 👁 watched, 2.5 s after click at 227,500<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.5 s after click at 227,500">

27. 👁 watched, 2.8 s after click at 227,500<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.8 s after click at 227,500">

28. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="ticking both sides records their order: the final screen">
