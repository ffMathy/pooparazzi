# WidgetReceipt · Undo on the widget takes the sleep back

✅ **Holds.** On real time, after one tap on Undo the 4×2 widget's status row read "Undone" and its sleep button "Start sleep" (watched screens 1 to 5, 0.6 s to 2.6 s after the tap). By 3.1 s the status row was empty and stayed empty, with the button still "Start sleep": about two seconds plus the tap and redraw delay. In an earlier try on the stepped clock, "Undone" still showed after four 0.85 s steps and cleared once the clock was back on real time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Undo on the widget takes the sleep back
Given a sleep just started on the widget
When the parent taps Undo on the widget
Then the status row reads "Undone" and the sleep button "Start sleep"
And two seconds later the status row is empty again
```

**Test data**

- a fresh US install with onboarding skipped and no logs, the baby awake
- a sleep started at 8:13 AM from the 4×2 widget and undone there, on the stepped clock
- a sleep started at 8:15 AM from the 4×2 widget and undone there, on real time

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 711,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 711,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 830,712">

11. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 830,712">

12. 👁 watched, click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 830,712">

13. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 830,712">

14. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 830,712">

15. 👁 watched, click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 830,712">

16. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 830,712">

17. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 830,712">

18. 👁 watched, click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 830,712">

19. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 830,712">

20. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 830,712">

21. 👁 watched, click at 711,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 711,712">

22. 👁 watched, 0.6 s after click at 711,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 711,712">

23. 👁 watched, 1.1 s after click at 711,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 711,712">

24. 👁 watched, 1.6 s after click at 711,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 711,712">

25. 👁 watched, 2.1 s after click at 711,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 711,712">

26. 👁 watched, 2.6 s after click at 711,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.6 s after click at 711,712">

27. 👁 watched, 3.1 s after click at 711,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 711,712">

28. 👁 watched, 3.6 s after click at 711,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.6 s after click at 711,712">

29. 👁 watched, click at 711,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 711,712">

30. 👁 watched, 0.6 s after click at 711,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 711,712">

31. 👁 watched, 1.1 s after click at 711,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 711,712">

32. 👁 watched, 1.6 s after click at 711,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 711,712">

33. 👁 watched, 2.1 s after click at 711,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 711,712">

34. 👁 watched, 2.6 s after click at 711,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.6 s after click at 711,712">

35. 👁 watched, 3.1 s after click at 711,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 711,712">

36. 👁 watched, 3.6 s after click at 711,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.6 s after click at 711,712">

37. 👁 watched, 4.1 s after click at 711,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 711,712">

38. 👁 watched, 4.6 s after click at 711,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.6 s after click at 711,712">

39. 👁 watched, click at 252,163<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 252,163">

40. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 252,163">

41. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 252,163">

42. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 252,163">

43. after: click at 830,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 830,712">

44. 👁 watched, 0.6 s after click at 264,82<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 264,82">

45. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 264,82">

46. 👁 watched, 1.6 s after click at 264,82<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 264,82">

47. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 264,82">

48. 👁 watched, 2.6 s after click at 264,82<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.6 s after click at 264,82">

49. 👁 watched, 3.1 s after click at 264,82<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.1 s after click at 264,82">

50. 👁 watched, 3.6 s after click at 264,82<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.6 s after click at 264,82">

51. 👁 watched, 4.1 s after click at 264,82<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 4.1 s after click at 264,82">

52. 👁 watched, 4.6 s after click at 264,82<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 4.6 s after click at 264,82">

53. 👁 watched, 5.1 s after click at 264,82<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 5.1 s after click at 264,82">

**The screen it ended on**, after: click at 264,82

<img src="final.png" width="512" alt="Undo on the widget takes the sleep back: the final screen">
