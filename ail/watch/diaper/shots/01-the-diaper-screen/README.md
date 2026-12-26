# WatchDiaper · the diaper screen

✅ **Holds.** Tapping the Diaper row on Main opened Diaper, reading "Diaper · 12:13 PM" (the time of the tap) over the Pee and Poop tiles, both "not checked", and Save, with no Colour or Texture. With the clock at 0.3 s a step, the controls were disabled at first and a tap on Pee within the half second was ignored: it stayed "not checked". The same tap after the half second ticked Pee, as the screen now shows, so the block had ended. Pee is ticked now only because of that control tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the diaper screen
Given the watch's Main
When the parent taps the Diaper row
Then Diaper reads "Diaper · " and the time of the tap, over the Pee and Poop tiles, both unticked, and Save
And there is no colour or texture yet, and for half a second nothing can be tapped
```

**Test data**

- the watch's clock set to 0.3 s a step, to check the half-second tap block
- a Diaper screen opened at 12:13 PM from Main, with Pee ticked afterwards as a control and not saved

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.6 s after click at 132,254<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 132,254">

6. 👁 watched, 1.1 s after click at 132,254<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 132,254">

7. 👁 watched, 1.6 s after click at 132,254<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 132,254">

8. after: click at 132,254<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 132,254">

9. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 75,712">

10. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 75,712">

11. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 75,712">

12. 👁 watched, click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 840,712">

13. after: click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 75,712">

14. after: click at 227,376<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,376">

15. 👁 watched, 0.4 s after click at 132,254<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.4 s after click at 132,254">

16. 👁 watched, 0.7 s after click at 132,254<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.7 s after click at 132,254">

17. 👁 watched, 1 s after click at 132,254<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1 s after click at 132,254">

18. 👁 watched, 1.3 s after click at 132,254<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.3 s after click at 132,254">

19. 👁 watched, click at 132,254<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 132,254">

20. 👁 watched, 0.4 s after click at 132,254<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.4 s after click at 132,254">

21. 👁 watched, 0.7 s after click at 132,254<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 132,254">

22. 👁 watched, 1 s after click at 132,254<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1 s after click at 132,254">

23. 👁 watched, 1.3 s after click at 132,254<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after click at 132,254">

24. 👁 watched, 1.6 s after click at 132,254<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 132,254">

**The screen it ended on**, after: click at 132,254

<img src="final.png" width="512" alt="the diaper screen: the final screen">
