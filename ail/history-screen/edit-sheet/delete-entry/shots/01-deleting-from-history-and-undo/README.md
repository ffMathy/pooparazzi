# DeleteEntry · deleting from History, and Undo

❌ **Does not hold.** I tapped Delete on the edit sheet of yesterday's Sleep (1:00 PM, 1h 00m), opened from History. The sheet did not close onto History with the row gone and a "Sleep deleted" note with Undo. Instead the app went back to its first-run screen "Your baby" (Name, Add birth date, Continue, Skip for now). No note and no Undo showed on any of the 6 screens watched over 3 s. The same thing happened the first time I tried. The scenario expects the row to be gone and the note "Sleep deleted" with Undo.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from History, and Undo
Given a sleep yesterday from 1:00 PM to 2:00 PM, its edit sheet open from History
When the parent taps Delete
Then the sheet closes, the row is gone, and the note reads "Sleep deleted" with Undo
And tapping Undo lists "Sleep · 1h 00m" again
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a sleep yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, logged through New: US with "sleep 1d 13:00 to 1d 14:00"

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 640,527">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: click at 159,297<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,297">

9. after: click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 263,59">

10. after: click at 159,429<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,429">

11. after: click at 288,22<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 288,22">

12. after: click at 204,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 204,27">

13. after: click at 363,711<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 363,711">

14. after: click at 204,27<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 204,27">

15. after: click at 36,78<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 36,78">

16. after: click at 159,297<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,297">

17. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 263,59">

18. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 263,59">

19. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 263,59">

20. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 263,59">

21. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 263,59">

22. 👁 watched, 3.1 s after click at 263,59<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 263,59">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
