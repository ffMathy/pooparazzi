# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** After choosing Yellow and Seedy and tapping Save, Logged reads "Pee + poop at 4:48 AM", the time of the Diaper tap (the title read 4:48 AM). The screen reader list says "Pee and poop at 4:48 AM". There is no second line of text: only the synced-with-phone icon and Undo follow it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a pee and poop diaper logged on the watch at 4:48 AM, with colour Yellow and texture Seedy

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 133,254<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 133,254">

6. after: click at 321,254<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 321,254">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 103,408<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 103,408">

9. after: scroll down at 227,340<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 227,340">

10. after: scroll down at 227,340<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,340">

11. after: click at 321,384<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 321,384">

12. after: click at 321,406<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 321,406">

13. 👁 watched, 0.6 s after click at 227,505<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,505">

14. 👁 watched, 1.1 s after click at 227,505<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,505">

15. 👁 watched, 1.6 s after click at 227,505<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,505">

16. 👁 watched, 2.1 s after click at 227,505<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,505">

17. 👁 watched, 2.6 s after click at 227,505<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 227,505">

18. 👁 watched, 3.1 s after click at 227,505<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 227,505">

**The screen it ended on**, after: click at 227,505

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
