# DeleteEntry · deleting from History, and Undo

✅ **Holds.** Tapping Delete in the edit sheet closed the sheet, removed the sleep row from Wed 23 Dec, and showed the note "Sleep deleted" with Undo. After tapping Undo, History lists "Sleep · 1h 00m", 1:00 PM – 2:00 PM, again under Yesterday, and the sleep total reads 1h 00m.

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
- a sleep yesterday (Wed 23 Dec) from 1:00 PM to 2:00 PM, on a freshly installed app in the US region

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 600,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 600,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 600,497">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 204,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 204,27">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: click at 36,78<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 36,78">

11. after: click at 160,298<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,298">

12. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 263,59">

13. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 263,59">

14. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 263,59">

15. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 263,59">

16. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 263,59">

17. 👁 watched, click at 266,589<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 266,589">

18. 👁 watched, 0.6 s after click at 266,589<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 266,589">

19. 👁 watched, 1.1 s after click at 266,589<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 266,589">

20. 👁 watched, 1.6 s after click at 266,589<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 266,589">

21. 👁 watched, 2.1 s after click at 266,589<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 266,589">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
