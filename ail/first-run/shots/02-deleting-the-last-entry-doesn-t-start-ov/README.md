# FirstRun · deleting the last entry doesn't start over

✅ **Holds.** After deleting the only entry (yesterday's 1:00 PM – 2:00 PM sleep), History stays on "Yesterday · Wed 23 Dec" reading "Nothing logged on this day.", with "Sleep deleted" and "Undo" at the bottom. Neither "Your baby" nor the introduction showed on any screen watched for about 4 s after the delete, nor on the screen now.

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
- a new US install with an unnamed baby, never asked about the baby
- one sleep logged yesterday, Wed 23 Dec 13:00 to 14:00, the only entry, then deleted from History

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,496">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1.5 s">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 36,78<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 36,78">

10. 👁 watched, 0.6 s after click at 160,298<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 160,298">

11. 👁 watched, 1.1 s after click at 160,298<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,298">

12. 👁 watched, 1.6 s after click at 160,298<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 160,298">

13. 👁 watched, click at 263,59<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 263,59">

14. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 263,59">

15. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 263,59">

16. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 263,59">

17. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 263,59">

18. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 263,59">

19. 👁 watched, 3.1 s after click at 263,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 263,59">

20. 👁 watched, 3.6 s after click at 263,59<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.6 s after click at 263,59">

21. 👁 watched, 4.1 s after click at 263,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 263,59">

**The screen it ended on**, after: click at 160,298

<img src="final.png" width="512" alt="deleting the last entry doesn't start over: the final screen">
