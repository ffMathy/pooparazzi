# DeleteEntry · deleting from History, and Undo

❌ **Does not hold.** After tapping Delete in the edit sheet of yesterday's Sleep (Sat 19 Dec, 1:00 PM–2:00 PM, 1h 00m), the app leaves History entirely and shows the onboarding screen "Your baby" (Name, Add birth date, Continue, Skip for now), as if reset or restarted. No "Sleep deleted" note with Undo appears in any of the 6 screens watched over 3.1 s, so Undo can't be tapped and "Sleep · 1h 00m" is never listed again. The scenario says the sheet closes, the row is gone and the note reads "Sleep deleted" with Undo. The same happened the first time Delete was tapped (step 8).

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
- a fresh US install with one sleep logged yesterday, Sat 19 Dec 13:00 to 14:00 (1h 00m), via the log box "sleep 1d 13:00 to 1d 14:00"

**Steps** (26)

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

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: click at 159,298<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,298">

9. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 263,59">

10. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 263,59">

11. 👁 watched, click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,429">

12. after: click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,59">

13. after: click at 288,22<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 288,22">

14. after: click at 204,26<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 204,26">

15. after: wait 1.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1.5 s">

16. after: click at 363,711<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 363,711">

17. after: click at 204,26<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 204,26">

18. after: wait 1.5 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 1.5 s">

19. after: click at 36,78<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 36,78">

20. after: click at 159,298<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,298">

21. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 263,59">

22. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 263,59">

23. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 263,59">

24. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 263,59">

25. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 263,59">

26. 👁 watched, 3.1 s after click at 263,59<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 263,59">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
