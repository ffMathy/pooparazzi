# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After Poop was ticked on a fresh Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, with none chosen (the last screen shows the textures with empty rings, Hard fully visible above Save). With the clock at 0.3 s a step, Yellow tapped as the very next action after the tick stayed unchosen, also after another step, so the colours were held; in earlier tries, a tap on Yellow later after the tick did choose it.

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

- a fresh Diaper opened from the watch's Main at 8:13 AM, with only Poop ticked, not saved
- two earlier Diapers with Poop ticked and Yellow chosen, left with Back without saving
- the simulator's clock set to 0.3 s a step for the tick and the tap on Yellow, then back to real time

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. 👁 watched, 0.4 s after click at 103,408<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after click at 103,408">

5. 👁 watched, 0.7 s after click at 103,408<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 103,408">

6. 👁 watched, 1 s after click at 103,408<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1 s after click at 103,408">

7. 👁 watched, 1.3 s after click at 103,408<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 103,408">

8. 👁 watched, 1.6 s after click at 103,408<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 103,408">

9. after: click at 103,408<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 103,408">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 103,408<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 103,408">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: click at 76,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 76,712">

17. after: click at 227,376<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,376">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. after: click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 840,712">

20. after: click at 103,408<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 103,408">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 840,712">

23. after: scroll down at 227,330<br>
   <img src="step-23.png" width="512" alt="step 23: after: scroll down at 227,330">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
