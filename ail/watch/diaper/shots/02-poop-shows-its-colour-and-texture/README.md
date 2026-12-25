# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard. None was chosen: the texture chips on this screen all show empty rings. Right after the tick the screen reader listed the colours as disabled, and a tap on Yellow within the half second did not choose it; the colours were enabled afterwards.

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

- an unsaved diaper on the watch with Poop ticked and no colour or texture chosen
- the test clock set to 0.3 s a step, so that Yellow could be tapped within half a second of the tick

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.3 s">

5. after: click at 103,408<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 103,408">

6. after: scroll down at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,345">

7. after: scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,345">

8. after: scroll down at 227,345<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
