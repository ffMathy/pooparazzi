# FirstRun · deleting the last entry doesn't start over

✅ **Holds.** After deleting the sleep from its edit sheet, History stays on 'Yesterday · Sun 20 Dec' showing 'Nothing logged on this day.', with a 'Sleep deleted' snackbar and its 'Undo' button; across all watched screens neither 'Your baby' nor the introduction appeared.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting the last entry doesn't start over
Given a phone with only a sleep logged yesterday and an unnamed baby, never asked about the baby
When the parent deletes that sleep from History
Then History stays, with "Sleep deleted" and Undo, and neither "Your baby" nor the introduction shows
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a fresh US install with only a sleep logged yesterday (Sun 20 Dec) 1:00 PM – 2:00 PM, baby left unnamed, never asked about the baby

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,27">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. 👁 watched, 0.6 s after click at 264,59<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 264,59">

8. 👁 watched, 1.1 s after click at 264,59<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 264,59">

9. 👁 watched, 1.6 s after click at 264,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 264,59">

10. 👁 watched, 2.1 s after click at 264,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 264,59">

11. 👁 watched, 2.6 s after click at 264,59<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 264,59">

12. 👁 watched, 3.1 s after click at 264,59<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 264,59">

**The screen it ended on**, after: click at 264,59

<img src="final.png" width="512" alt="deleting the last entry doesn't start over: the final screen">
