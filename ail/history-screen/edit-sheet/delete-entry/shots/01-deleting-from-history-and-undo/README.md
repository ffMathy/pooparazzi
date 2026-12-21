# DeleteEntry · deleting from History, and Undo

✅ **Holds.** After Delete the edit sheet closed, the row was gone and a note at the bottom read "Sleep deleted" with Undo. Tapping Undo listed "Sleep · 1h 00m" (1:00 PM – 2:00 PM) under Yesterday again, and the summary shows 1h 00m sleep.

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
- a sleep on Sun 20 Dec (yesterday) from 13:00 to 14:00, logged on a fresh US install

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,520<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,520">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

6. after: click at 160,297<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,297">

7. 👁 watched, 0.6 s after click at 262,59<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 262,59">

8. 👁 watched, 1.1 s after click at 262,59<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 262,59">

9. 👁 watched, 1.6 s after click at 262,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 262,59">

10. 👁 watched, click at 266,588<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 266,588">

11. 👁 watched, 0.6 s after click at 266,588<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 266,588">

12. 👁 watched, 1.1 s after click at 266,588<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 266,588">

13. 👁 watched, 1.6 s after click at 266,588<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 266,588">

14. 👁 watched, 2.1 s after click at 266,588<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 266,588">

**The screen it ended on**, after: click at 262,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
