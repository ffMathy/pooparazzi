# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo the receipt closed, the notice read "Undone" in place of Today, and the sleep button read "Start sleep" again. The notice was still shown at 2.1 s and gone by 2.5 s, with the Today summary back.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a sleep start
Given the receipt of a sleep started now
When the parent taps Undo
Then the receipt closes and the notice reads "Undone"
And the sleep button reads "Start sleep" again
And two seconds later the notice is gone
```

**Test data**

- a fresh US install with no logs, past onboarding
- a sleep started now with Start sleep, then undone from its receipt

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 288,23">

10. 👁 watched, click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,641">

11. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,641">

12. 👁 watched, click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,378">

13. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 159,378">

14. 👁 watched, click at 264,540<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 264,540">

15. 👁 watched, 0.5 s after click at 264,540<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after click at 264,540">

16. 👁 watched, 0.9 s after click at 264,540<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 264,540">

17. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after click at 264,540">

18. 👁 watched, 1.7 s after click at 264,540<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after click at 264,540">

19. 👁 watched, 2.1 s after click at 264,540<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 264,540">

20. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.5 s after click at 264,540">

21. 👁 watched, 2.9 s after click at 264,540<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.9 s after click at 264,540">

22. 👁 watched, 3.3 s after click at 264,540<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.3 s after click at 264,540">

23. 👁 watched, 3.7 s after click at 264,540<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.7 s after click at 264,540">

24. 👁 watched, 4.2 s after click at 264,540<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.2 s after click at 264,540">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
