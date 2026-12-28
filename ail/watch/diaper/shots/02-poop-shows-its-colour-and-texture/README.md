# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After Poop was ticked once on a freshly opened Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard. Scrolling through them showed every one unchosen; the final screen shows the textures with empty rings, down to Hard above Save. A tap on Yellow made one 0.3 s clock step after the tick was ignored: Yellow stayed unchosen, also after a further step. In an earlier try, a tap about 0.6 s after the tick did choose Yellow, so the colours are held back only for about the first half second.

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

- Diaper opened from Main's Diaper row at 2:46 AM, with Poop ticked and nothing saved

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 103,408<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 103,408">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
