# WatchSide · saving a breast feed with no side

✅ **Holds.** After one tap on Save with neither side ticked, Logged showed "Breast at 7:55 PM", the time of the Feed tap, with no side or order line under it (the time only wraps within the same text). The screen reader list also reads just "Breast at 7:55 PM", with no sides. Logged then closed by itself to Main, whose Feed row reads "just now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a breast feed with no side
Given Side, opened just now
When the parent taps Save
Then Logged reads "Breast at" the time of the Feed tap, with no second line
```

**Test data**

- a new watch with nothing logged
- a breast feed with no side, logged on the watch at 7:55 PM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,264<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,264">

5. 👁 watched, 0.5 s after click at 227,500<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,500">

6. 👁 watched, 0.9 s after click at 227,500<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,500">

7. 👁 watched, 1.3 s after click at 227,500<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,500">

8. 👁 watched, 1.7 s after click at 227,500<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.7 s after click at 227,500">

9. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 227,500">

10. 👁 watched, 2.5 s after click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.5 s after click at 227,500">

11. 👁 watched, 2.9 s after click at 227,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.9 s after click at 227,500">

12. 👁 watched, 3.3 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.3 s after click at 227,500">

13. 👁 watched, 3.7 s after click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.7 s after click at 227,500">

14. 👁 watched, 4.1 s after click at 227,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="saving a breast feed with no side: the final screen">
