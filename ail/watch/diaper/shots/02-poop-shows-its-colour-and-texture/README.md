# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop once on a freshly opened Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, every one with none chosen (seen while scrolling down; the screen now shows the textures with empty rings, Hard included). Right after the tick the colours read "disabled", and a tap on Yellow then left it unchosen once the colours became enabled.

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

- a fresh, unsaved Diaper opened from the watch's Main with Poop ticked, the clock set to 0.3 s a step

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. 👁 watched, 0.4 s after click at 103,408<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.4 s after click at 103,408">

7. 👁 watched, 0.7 s after click at 103,408<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 103,408">

8. 👁 watched, 1 s after click at 103,408<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1 s after click at 103,408">

9. 👁 watched, 1.3 s after click at 103,408<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 103,408">

10. 👁 watched, 1.6 s after click at 103,408<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 103,408">

11. after: click at 103,408<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 103,408">

12. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 841,712">

13. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 841,712">

14. 👁 watched, click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 75,712">

15. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 75,712">

16. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 75,712">

17. 👁 watched, click at 227,376<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,376">

18. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,376">

19. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,376">

20. 👁 watched, 1.6 s after click at 227,376<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,376">

21. 👁 watched, click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 950,712">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, click at 321,254<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 321,254">

24. 👁 watched, 0.6 s after click at 321,254<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 321,254">

25. 👁 watched, 1.1 s after click at 321,254<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 321,254">

26. after: click at 841,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 841,712">

27. 👁 watched, 0.6 s after click at 103,408<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 103,408">

28. 👁 watched, scroll down at 227,350<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, scroll down at 227,350">

29. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after scroll down at 227,350">

30. 👁 watched, scroll down at 227,350<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, scroll down at 227,350">

31. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after scroll down at 227,350">

32. 👁 watched, scroll down at 227,350<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, scroll down at 227,350">

33. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after scroll down at 227,350">

34. 👁 watched, scroll down at 227,350<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, scroll down at 227,350">

35. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after scroll down at 227,350">

36. 👁 watched, 1.1 s after scroll down at 227,350<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after scroll down at 227,350">

37. after: click at 103,408<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 103,408">

38. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after scroll down at 227,350">

39. 👁 watched, 1.1 s after scroll down at 227,350<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after scroll down at 227,350">

**The screen it ended on**, after: scroll down at 227,350

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
