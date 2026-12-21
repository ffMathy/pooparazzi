# DeleteEntry · deleting from History, and Undo

✅ **Holds.** Tapping Delete closed the edit sheet and removed the 1:00 PM – 2:00 PM sleep row from yesterday. The note at the bottom read "Sleep deleted" with an Undo action. After tapping Undo, History for Yesterday · Sun 20 Dec lists "Sleep · 1h 00m" (1:00 PM – 2:00 PM) again and the totals read 1h 00m sleep.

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
- a sleep on Sun 20 Dec (yesterday) from 1:00 PM to 2:00 PM, logged on a fresh US install

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 640,526">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: click at 160,298<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,298">

9. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 263,59">

10. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 263,59">

11. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 263,59">

12. 👁 watched, click at 266,588<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 266,588">

13. 👁 watched, 0.6 s after click at 266,588<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 266,588">

14. 👁 watched, 1.1 s after click at 266,588<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 266,588">

15. 👁 watched, 1.6 s after click at 266,588<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 266,588">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
