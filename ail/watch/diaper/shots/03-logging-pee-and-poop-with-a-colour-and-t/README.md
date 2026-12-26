# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy and tapping Save, Logged reads "Pee + poop at 6:36 AM", the time shown in the Diaper title when the row was tapped. The screen reader reads "Pee and poop at 6:36 AM". No second line follows: below it are only the synced-with-phone icon and Undo, with no colour or texture named.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a diaper logged on the watch at 6:36 AM with Pee and Poop ticked, colour Yellow and texture Seedy

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 226,430<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 226,430">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 226,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 226,376">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 132,254<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 132,254">

8. after: click at 320,254<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 320,254">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 102,408<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 102,408">

11. after: scroll down at 226,350<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 226,350">

12. after: scroll down at 226,330<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 226,330">

13. after: click at 320,385<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 320,385">

14. after: click at 320,408<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 320,408">

15. 👁 watched, 0.6 s after click at 226,500<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 226,500">

16. 👁 watched, 1.1 s after click at 226,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 226,500">

17. 👁 watched, 1.6 s after click at 226,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 226,500">

18. 👁 watched, 2.1 s after click at 226,500<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 226,500">

**The screen it ended on**, after: click at 226,500

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
