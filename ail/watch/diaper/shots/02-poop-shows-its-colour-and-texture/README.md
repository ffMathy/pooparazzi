# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and, on scrolling, "Texture" over Watery, Seedy, Mushy, Formed and Hard, with none chosen. With the clock stepped at 0.3 s, a tap on Yellow right after the tick, while the colours read as disabled, left Yellow not chosen, also after one more step. The same tap once the hold was over chose Yellow, as the screen now shows ("Yellow · selected").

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

- an unsaved diaper opened at 10:56 PM with Poop ticked, unticked and ticked again, then Yellow chosen as a control after the hold

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: click at 825,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 825,712">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

6. after: scroll down at 227,330<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,330">

7. after: click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 825,712">

8. after: scroll down at 227,330<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,330">

9. after: click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 825,712">

10. after: scroll up at 227,330<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 227,330">

11. after: click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 695,712">

12. after: click at 320,254<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 320,254">

13. after: click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 825,712">

14. after: click at 320,254<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 320,254">

15. after: click at 103,405<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 103,405">

**The screen it ended on**, after: click at 103,405

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
