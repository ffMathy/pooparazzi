# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy with Pee and Poop ticked and tapping Save, Logged reads "Pee + poop at 10:57 PM", the time of the Diaper tap (the Diaper title said 10:57 PM). The screen reader reads "Pee and poop at 10:57 PM". There is no second line of text under it: only the synced-with-phone icon and Undo follow.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a diaper logged on the watch at 10:57 PM with Pee and Poop ticked, colour Yellow and texture Seedy

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 133,254<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 133,254">

6. after: click at 321,254<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 321,254">

7. after: click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 825,712">

8. after: click at 103,410<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 103,410">

9. 👁 watched, 0.6 s after scroll down at 227,340<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after scroll down at 227,340">

10. 👁 watched, 1.1 s after scroll down at 227,340<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after scroll down at 227,340">

11. 👁 watched, scroll down at 227,340<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 227,340">

12. 👁 watched, 0.6 s after scroll down at 227,340<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after scroll down at 227,340">

13. 👁 watched, 1.1 s after scroll down at 227,340<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after scroll down at 227,340">

14. 👁 watched, click at 320,366<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 320,366">

15. after: scroll down at 227,340<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 227,340">

16. after: click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 825,712">

17. 👁 watched, 0.6 s after click at 320,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 320,345">

18. 👁 watched, 1.1 s after click at 320,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 320,345">

19. 👁 watched, 1.6 s after click at 320,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 320,345">

20. after: click at 320,345<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 320,345">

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

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
