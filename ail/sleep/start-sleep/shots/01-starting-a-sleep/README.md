# StartSleep · starting a sleep

❌ **Does not hold.** Start sleep worked in only 1 of 3 tries. Twice, with the baby awake on Home (once after a fresh install, once after going to History and back), one tap on Start sleep showed the button's ripple, but no receipt opened and the button still read "Start sleep"; the second time I watched 10 screens after the tap. The spec says the receipt reads "Sleep started" and the button now reads "Woke up". On the third try, after another fresh install, every Then held: "Sleep started" over 9:20 PM with Undo, −15m, −10m, −5m and +5m (dimmed, read as "5 minutes later, button, disabled"), Edit and Done, the button read as "Woke up", and the Lamp showing "Asleep", "just now", 9:20 PM. That time Android's notification permission prompt opened over the receipt and I tapped Allow. I don't know why the first two taps did nothing.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- a fresh US install with the onboarding and tour skipped, no logs added, baby awake: two taps on Start sleep that started nothing
- a second fresh US install set up the same way: a sleep started at 9:20 PM, still running

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,641">

8. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,641">

9. 👁 watched, click at 204,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 204,27">

10. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 204,27">

11. 👁 watched, click at 26,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 26,27">

12. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 26,27">

13. 👁 watched, click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,641">

14. 👁 watched, 0.5 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after click at 160,641">

15. 👁 watched, 0.9 s after click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.9 s after click at 160,641">

16. 👁 watched, 1.3 s after click at 160,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 160,641">

17. 👁 watched, 1.7 s after click at 160,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.7 s after click at 160,641">

18. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 160,641">

19. 👁 watched, 2.5 s after click at 160,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.5 s after click at 160,641">

20. 👁 watched, 2.9 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.9 s after click at 160,641">

21. 👁 watched, 3.3 s after click at 160,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.3 s after click at 160,641">

22. 👁 watched, 3.7 s after click at 160,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.7 s after click at 160,641">

23. 👁 watched, click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 359,712">

24. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 359,712">

25. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 6.1 s after click at 359,712">

26. 👁 watched, click at 160,429<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 160,429">

27. after: click at 160,641<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 160,641">

28. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.2 s after click at 288,23">

29. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after click at 288,23">

30. 👁 watched, click at 160,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 160,641">

31. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 160,641">

32. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 160,641">

33. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 160,641">

34. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 160,641">

35. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.6 s after click at 160,641">

36. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 160,641">

37. 👁 watched, 3.6 s after click at 160,641<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.6 s after click at 160,641">

38. 👁 watched, 4.1 s after click at 160,641<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.1 s after click at 160,641">

39. 👁 watched, 4.6 s after click at 160,641<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 4.6 s after click at 160,641">

40. 👁 watched, click at 159,378<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 159,378">

41. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 159,378">

42. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 159,378">

43. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 159,378">

44. 👁 watched, scroll down at 620,120<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, scroll down at 620,120">

45. after: click at 288,23<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 288,23">

**The screen it ended on**, after: scroll up at 620,120

<img src="final.png" width="512" alt="starting a sleep: the final screen">
