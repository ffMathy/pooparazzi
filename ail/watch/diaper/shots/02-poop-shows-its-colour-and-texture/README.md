# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After Poop was ticked once, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard. None was chosen: every ring is empty and the screen reader list marks none as chosen. With the clock at 0.3 s a step, the colours read "radiobutton, disabled" right after the tick, and an immediate tap on Yellow left it unchosen. They were enabled afterwards, still with none chosen.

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

- a Diaper screen opened from Main at 6:36 AM with only Poop ticked, not saved
- the test clock set to 0.3 s a step, to tap within the half second after the tick

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 321,254<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 321,254">

4. after: click at 103,408<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 103,408">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: click at 76,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 76,712">

7. after: click at 240,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 240,376">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 321,254<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 321,254">

10. after: click at 103,408<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 103,408">

11. after: scroll down at 227,350<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,350">

12. after: scroll down at 227,330<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,330">

13. after: scroll down at 227,330<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 227,330">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
