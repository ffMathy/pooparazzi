# StatisticsChart · pressing a bar shows its day, value and kinds

✅ **Holds.** On the first press of yesterday's bar (the screens watched after step 13), "Sun 20 Dec · 2" took the place of the dates, the legend read "Poop only 2" and "Pee + poop 0", and the other bars faded. After the second press (step 14), the readout is gone: the chart again shows "21 Nov" and "20 Dec" under the bars, and the legend reads "Poop only 1.3" and "Pee + poop 0.0".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 AM on Thu 17, Fri 18, Sat 19 and Sun 20 Dec, and one more at 1:00 PM on Sun 20 Dec (yesterday); today is Mon 21 Dec

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,470<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,470">

3. after: click at 285,470<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,470">

4. after: click at 285,470<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,470">

5. after: click at 285,470<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 285,470">

6. after: click at 285,470<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 285,470">

7. after: click at 285,470<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 285,470">

8. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 285,480">

9. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 285,480">

10. 👁 watched, click at 285,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 285,480">

11. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 285,480">

12. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 285,480">

13. 👁 watched, drag from 285,480 to 285,470<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, drag from 285,480 to 285,470">

14. 👁 watched, 0.5 s after drag from 285,480 to 285,470<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after drag from 285,480 to 285,470">

15. 👁 watched, 0.9 s after drag from 285,480 to 285,470<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.9 s after drag from 285,480 to 285,470">

16. 👁 watched, 1.3 s after drag from 285,480 to 285,470<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after drag from 285,480 to 285,470">

17. 👁 watched, 1.7 s after drag from 285,480 to 285,470<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.7 s after drag from 285,480 to 285,470">

18. 👁 watched, click at 285,470<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 285,470">

19. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 285,470">

20. 👁 watched, 1.1 s after click at 285,470<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 285,470">

21. 👁 watched, click at 285,470<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 285,470">

22. 👁 watched, 0.5 s after click at 285,470<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 285,470">

23. 👁 watched, 0.9 s after click at 285,470<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.9 s after click at 285,470">

24. 👁 watched, 1.3 s after click at 285,470<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 285,470">

25. 👁 watched, 1.7 s after click at 285,470<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.7 s after click at 285,470">

26. 👁 watched, click at 285,470<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 285,470">

27. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 285,470">

28. 👁 watched, 1.1 s after click at 285,470<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 285,470">

29. 👁 watched, click at 285,470<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 285,470">

30. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 285,470">

31. 👁 watched, 1.1 s after click at 285,470<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 285,470">

32. 👁 watched, 1.6 s after click at 285,470<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 285,470">

33. 👁 watched, 2.1 s after click at 285,470<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 285,470">

34. 👁 watched, click at 285,470<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 285,470">

35. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 285,470">

36. 👁 watched, 1.1 s after click at 285,470<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 285,470">

37. 👁 watched, 1.6 s after click at 285,470<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 285,470">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
