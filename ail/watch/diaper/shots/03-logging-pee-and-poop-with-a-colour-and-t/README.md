# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy and tapping Save, Logged read "Pee + poop at 8:14 AM", the time of the Diaper tap (the clock was at 8:15 by Save). The screen reader list gave "Pee and poop at 8:14 AM". No second line with colour or texture was shown, only the check, the phone sync icon and Undo.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a diaper logged on the watch at 8:14 AM with Pee and Poop ticked, colour Yellow, texture Seedy

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, click at 132,254<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 132,254">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

6. after: click at 320,254<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 320,254">

7. after: click at 102,410<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 102,410">

8. after: scroll down at 227,346<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,346">

9. after: scroll down at 227,346<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 227,346">

10. after: scroll down at 227,300<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,300">

11. after: scroll down at 227,300<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,300">

12. after: scroll down at 227,300<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,300">

13. after: click at 320,382<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 320,382">

14. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,500">

15. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,500">

16. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,500">

17. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 227,500">

18. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 227,500">

19. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
