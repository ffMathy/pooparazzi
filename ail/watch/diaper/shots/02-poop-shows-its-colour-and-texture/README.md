# WatchDiaper · poop shows its colour and texture

✅ **Holds.** After Poop was ticked, "Colour" appeared over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard, every one with an empty ring or no check, so none chosen. Right after the tick the screen reader listed the colours as "radiobutton, disabled", and a tap on Yellow in that time left it unchosen; the colours were enabled afterwards.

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

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. 👁 watched, 0.5 s after click at 103,412<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 103,412">

6. 👁 watched, 0.9 s after click at 103,412<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 103,412">

7. 👁 watched, 1.3 s after click at 103,412<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 103,412">

8. 👁 watched, 1.7 s after click at 103,412<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.7 s after click at 103,412">

9. 👁 watched, scroll down at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, scroll down at 227,345">

10. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after scroll down at 227,345">

11. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after scroll down at 227,345">

12. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after scroll down at 227,345">

13. 👁 watched, scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, scroll down at 227,345">

14. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after scroll down at 227,345">

15. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after scroll down at 227,345">

16. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after scroll down at 227,345">

17. 👁 watched, scroll down at 227,300<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, scroll down at 227,300">

18. 👁 watched, 0.6 s after scroll down at 227,300<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after scroll down at 227,300">

19. 👁 watched, 1.1 s after scroll down at 227,300<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after scroll down at 227,300">

20. 👁 watched, 1.6 s after scroll down at 227,300<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after scroll down at 227,300">

21. 👁 watched, 2.1 s after scroll down at 227,300<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after scroll down at 227,300">

**The screen it ended on**, after: click at 103,412

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
