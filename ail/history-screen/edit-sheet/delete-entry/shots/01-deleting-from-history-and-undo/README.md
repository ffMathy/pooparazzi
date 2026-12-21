# DeleteEntry · deleting from History, and Undo

❌ **Does not hold.** Delete closed the sheet, removed the row and showed the "Sleep deleted" note with Undo. But after tapping Undo, yesterday (Sun 20 Dec) still read "Nothing logged on this day" instead of listing "Sleep · 1h 00m". After going to Today and back, History stays on "Today · Mon 21 Dec" with Previous day disabled (the reader lists "Previous day · button, disabled"), so the sleep was not restored. The spec says tapping Undo lists "Sleep · 1h 00m" again.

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
- a sleep logged on Sun 20 Dec from 13:00 to 14:00, at a fresh US install

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: click at 160,297<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,297">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 263,59">

11. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 263,59">

12. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 263,59">

13. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 263,59">

14. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 263,59">

15. 👁 watched, click at 266,588<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 266,588">

16. 👁 watched, 0.6 s after click at 266,588<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 266,588">

17. 👁 watched, 1.1 s after click at 266,588<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 266,588">

18. 👁 watched, 1.6 s after click at 266,588<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 266,588">

19. 👁 watched, click at 283,78<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 283,78">

20. after: click at 263,59<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 263,59">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
