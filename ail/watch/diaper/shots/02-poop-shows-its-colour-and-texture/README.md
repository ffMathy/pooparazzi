# WatchDiaper · poop shows its colour and texture

✅ **Holds.** On a freshly opened Diaper, one tick of Poop showed "Colour" over Yellow, Green, Brown, Black, Red and Pale, and "Texture" over Watery, Seedy, Mushy, Formed and Hard (the last ones seen by scrolling), none chosen. Right after the tick the colours read disabled, and an immediate tap on Yellow left it unchosen; a moment later the colours no longer read disabled.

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

- a fresh Diaper opened from the watch's Main, with Poop ticked once and nothing saved

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 103,408<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 103,408">

7. after: click at 76,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 76,712">

8. after: click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,376">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 321,254<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 321,254">

11. after: click at 103,408<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 103,408">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. 👁 watched, 0.6 s after scroll down at 227,300<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after scroll down at 227,300">

15. 👁 watched, 1.1 s after scroll down at 227,300<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after scroll down at 227,300">

16. 👁 watched, scroll down at 227,300<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, scroll down at 227,300">

17. 👁 watched, 0.6 s after scroll down at 227,300<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after scroll down at 227,300">

18. 👁 watched, 1.1 s after scroll down at 227,300<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after scroll down at 227,300">

19. 👁 watched, 1.6 s after scroll down at 227,300<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after scroll down at 227,300">

20. 👁 watched, 2.1 s after scroll down at 227,300<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after scroll down at 227,300">

**The screen it ended on**, after: scroll down at 227,300

<img src="final.png" width="512" alt="poop shows its colour and texture: the final screen">
