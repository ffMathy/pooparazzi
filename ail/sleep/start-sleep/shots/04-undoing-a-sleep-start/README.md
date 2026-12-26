# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo on the "Sleep started" receipt, the receipt closed, the notice read "Undone" in place of Today, and the sleep button read "Start sleep" again (watched screens 1 to 5, 0.5 s to 2.1 s). From watched screen 6, at 2.5 s, the notice was gone and Today was back, with the button still reading "Start sleep".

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

- a fresh US install with onboarding skipped and no logs
- a sleep started now (3:51 AM) with Start sleep, then undone from its receipt

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,378">

7. 👁 watched, 0.5 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 264,540">

8. 👁 watched, 0.9 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 264,540">

9. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 264,540">

10. 👁 watched, 1.7 s after click at 264,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 264,540">

11. 👁 watched, 2.1 s after click at 264,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 264,540">

12. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.5 s after click at 264,540">

13. 👁 watched, 2.9 s after click at 264,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.9 s after click at 264,540">

14. 👁 watched, 3.3 s after click at 264,540<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.3 s after click at 264,540">

15. 👁 watched, 3.7 s after click at 264,540<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.7 s after click at 264,540">

16. 👁 watched, 4.1 s after click at 264,540<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
