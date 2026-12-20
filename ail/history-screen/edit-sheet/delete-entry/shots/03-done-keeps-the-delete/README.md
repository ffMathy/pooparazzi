# DeleteEntry · Done keeps the delete

✅ **Holds.** After tapping Done on the 'Feed deleted' receipt, the receipt sheet is gone and Home's Lamp still reads 'No feeds yet'. Today shows 0 feeds, so the delete was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Done keeps the delete
Given a feed deleted from the Lamp's edit sheet
When the parent taps Done on its receipt
Then the receipt closes and the Lamp still reads "No feeds yet"
```

**Test data**

- a feed logged through Feed › Just the time (1:36 AM), then deleted from the Lamp's edit sheet

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,131<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,131">

4. after: click at 263,59<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 263,59">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 363,712">

8. after: click at 160,131<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,131">

9. after: click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 263,59">

10. after: click at 160,429<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,429">

11. after: click at 288,22<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 288,22">

12. after: click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 85,553">

13. after: click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,641">

14. after: click at 160,131<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,131">

15. after: click at 263,59<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 263,59">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="Done keeps the delete: the final screen">
