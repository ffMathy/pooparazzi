# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy and tapping Save, Logged read "Pee + poop at 2:49 AM", the time of the Diaper tap, and the screen reader list spoke it as "Pee and poop at 2:49 AM". There was no second line: only the synced-with-phone icon and Undo were under it. Logged then closed by itself back to Main.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a new watch with no logs
- a pee and poop diaper, Yellow and Seedy, logged on the watch at 2:49 AM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 132,254<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 132,254">

5. after: click at 320,254<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 320,254">

6. after: click at 103,410<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 103,410">

7. after: scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,345">

8. after: scroll down at 227,330<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,330">

9. after: scroll down at 227,330<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 227,330">

10. after: click at 345,408<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 345,408">

11. 👁 watched, 0.6 s after click at 227,505<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,505">

12. 👁 watched, 1.1 s after click at 227,505<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,505">

13. 👁 watched, 1.6 s after click at 227,505<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,505">

14. 👁 watched, 2.1 s after click at 227,505<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,505">

15. 👁 watched, 2.6 s after click at 227,505<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 227,505">

16. 👁 watched, 3.1 s after click at 227,505<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 227,505">

**The screen it ended on**, after: click at 227,505

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
