# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop on a freshly opened Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, with none chosen (all five texture rings are empty on the final screen). Right after the tick the colours were disabled and a tap on Yellow was ignored. Once the half second had passed they were enabled, still with none chosen. In an earlier run, a tap on Yellow more than half a second after the tick was accepted.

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

- a freshly opened Diaper with Poop ticked and nothing saved, with the clock at 0.3 s a step

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. 👁 watched, 0.6 s after click at 103,408<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 103,408">

7. 👁 watched, 1.1 s after click at 103,408<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 103,408">

8. 👁 watched, 1.6 s after click at 103,408<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 103,408">

9. 👁 watched, 2.1 s after click at 103,408<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 103,408">

10. after: click at 103,408<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 103,408">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 76,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 76,712">

13. after: click at 227,376<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,376">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 321,254<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 321,254">

16. after: click at 103,408<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 103,408">

17. after: scroll down at 227,350<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 227,350">

18. after: scroll down at 227,330<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 227,330">

19. after: scroll down at 227,300<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 227,300">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
