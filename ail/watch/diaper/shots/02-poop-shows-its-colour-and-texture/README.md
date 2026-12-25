# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After ticking Poop on a freshly opened Diaper, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, with none chosen (the final screen shows all five textures with empty rings). On the watched screens the colours were disabled from about 0.3 to 0.7 s after the tick and enabled from 0.9 s, so they couldn't be tapped for the half second after it.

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

- nothing typed or made beyond what the steps below show

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 240,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,376">

4. 👁 watched, 0.3 s after click at 320,254<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.3 s after click at 320,254">

5. 👁 watched, 0.5 s after click at 320,254<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 320,254">

6. 👁 watched, 0.7 s after click at 320,254<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 320,254">

7. 👁 watched, 0.9 s after click at 320,254<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 320,254">

8. 👁 watched, 1.1 s after click at 320,254<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 320,254">

9. after: click at 320,254<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 320,254">

10. after: scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,345">

11. after: scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,345">

12. after: scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,300

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
