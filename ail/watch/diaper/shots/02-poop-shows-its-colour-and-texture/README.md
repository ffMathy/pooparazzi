# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop on a freshly opened Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, none chosen (seen by scrolling through the list). Right after the tick, with the clock at 0.3 s a step, the screen reader panel listed the colours as disabled and a tap on Yellow was ignored: nothing was chosen. Well after the hold, a tap on Yellow chose it ("Yellow · selected", with a check), so the colours can be tapped once the hold is over.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: poop shows its colour and texture
Given Diaper, opened just now
When the parent ticks Poop
Then "Colour" appears over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, none chosen
And for half a second after the tick the colours can't be tapped
```

**Test data**

- a diaper opened from Main and not saved, with Poop ticked and, after the checks, Yellow chosen
- the watch simulator's clock set to 0.3 s a step to test the half-second hold

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,376">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. 👁 watched, 0.6 s after click at 103,408<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 103,408">

7. 👁 watched, 1.1 s after click at 103,408<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 103,408">

8. 👁 watched, 1.6 s after click at 103,408<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 103,408">

9. after: click at 103,408<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 103,408">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 76,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 76,712">

12. after: click at 227,376<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,376">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. 👁 watched, 0.4 s after click at 320,254<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.4 s after click at 320,254">

15. 👁 watched, 0.7 s after click at 320,254<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 320,254">

16. 👁 watched, 1 s after click at 320,254<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1 s after click at 320,254">

17. after: click at 320,254<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 320,254">

18. 👁 watched, 0.4 s after click at 103,408<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.4 s after click at 103,408">

19. 👁 watched, 0.7 s after click at 103,408<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 103,408">

20. 👁 watched, scroll down at 227,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, scroll down at 227,345">

21. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after scroll down at 227,345">

22. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after scroll down at 227,345">

23. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after scroll down at 227,345">

24. 👁 watched, scroll down at 227,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, scroll down at 227,345">

25. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after scroll down at 227,345">

26. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after scroll down at 227,345">

27. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after scroll down at 227,345">

28. 👁 watched, scroll down at 227,345<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, scroll down at 227,345">

29. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after scroll down at 227,345">

30. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after scroll down at 227,345">

31. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after scroll down at 227,345">

32. 👁 watched, scroll down at 227,345<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, scroll down at 227,345">

33. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after scroll down at 227,345">

34. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after scroll down at 227,345">

35. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after scroll down at 227,345">

36. 👁 watched, scroll up at 227,345<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, scroll up at 227,345">

37. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after scroll up at 227,345">

38. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after scroll up at 227,345">

39. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after scroll up at 227,345">

40. 👁 watched, 2.1 s after scroll up at 227,345<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after scroll up at 227,345">

41. after: click at 103,408<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 103,408">

42. 👁 watched, 0.6 s after click at 114,200<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 114,200">

43. 👁 watched, 1.1 s after click at 114,200<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 114,200">

44. 👁 watched, 1.6 s after click at 114,200<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 114,200">

45. 👁 watched, click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 950,712">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 950,712">

48. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 950,712">

49. 👁 watched, click at 107,225<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 107,225">

50. 👁 watched, 0.6 s after click at 107,225<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 107,225">

51. 👁 watched, 1.1 s after click at 107,225<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 107,225">

52. 👁 watched, 1.6 s after click at 107,225<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 107,225">

53. 👁 watched, 2.1 s after click at 107,225<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 107,225">

**The screen it ended on**, after: click at 114,200

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
