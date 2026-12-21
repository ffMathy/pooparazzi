# FirstRun · deleting the last entry doesn't start over

✅ **Holds.** After Delete in Edit sleep, History stays on 'Yesterday · Sun 20 Dec' reading 'Nothing logged on this day.' with a 'Sleep deleted' snackbar and Undo. Over 3 s of watched screens and now, neither 'Your baby' nor the introduction appeared; TalkBack lists only History's controls.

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
- a new US install whose only log is a sleep yesterday (Sun 20 Dec) 13:00–14:00, baby unnamed; it opened on Home without asking about the baby

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 36,78<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 36,78">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 263,59<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 263,59">

9. after: click at 264,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 264,591">

10. after: click at 160,298<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,298">

11. after: click at 264,59<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 264,59">

12. after: wait 2.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 2.5 s">

13. after: click at 364,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 364,712">

14. after: click at 204,26<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 204,26">

15. after: click at 36,78<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 36,78">

16. after: click at 160,298<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,298">

17. 👁 watched, 0.6 s after click at 264,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 264,59">

18. 👁 watched, 1.1 s after click at 264,59<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 264,59">

19. 👁 watched, 1.6 s after click at 264,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 264,59">

20. 👁 watched, 2.1 s after click at 264,59<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 264,59">

21. 👁 watched, 2.6 s after click at 264,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 264,59">

22. 👁 watched, 3.1 s after click at 264,59<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 264,59">

**The screen it ended on**, after: click at 264,59

<img src="final.png" width="512" alt="deleting the last entry doesn't start over: the final screen">
