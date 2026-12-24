# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy with Pee and Poop ticked and tapping Save, Logged read "Pee + poop at 6:16 PM", the time of the Diaper tap (the clock was already 6:17), and the screen reader read "Pee and poop at 6:16 PM". There was no second line: only the check, the synced-with-phone icon and Undo were shown besides it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a diaper opened at 6:16 PM with Pee and Poop ticked, colour Yellow and texture Seedy, saved from the watch

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 132,255<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 132,255">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. 👁 watched, 0.6 s after click at 320,255<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 320,255">

8. 👁 watched, 1.1 s after click at 320,255<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 320,255">

9. after: click at 320,255<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 320,255">

10. 👁 watched, 0.6 s after click at 95,410<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 95,410">

11. 👁 watched, 1.1 s after click at 95,410<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 95,410">

12. after: click at 95,410<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 95,410">

13. after: scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 227,345">

14. after: scroll down at 227,300<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 227,300">

15. after: scroll down at 227,300<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 227,300">

16. after: scroll down at 227,300<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll down at 227,300">

17. after: scroll down at 227,300<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 227,300">

18. 👁 watched, 0.6 s after click at 321,382<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 321,382">

19. 👁 watched, 1.1 s after click at 321,382<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 321,382">

20. after: click at 321,382<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 321,382">

21. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,500">

22. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,500">

23. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 227,500">

24. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 227,500">

25. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 227,500">

26. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
