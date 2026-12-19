# Diapers · cancel logs nothing

❌ **Does not hold.** The Given needs Pee ticked on the Diaper sheet, but Pee cannot be ticked. After repeated single taps on the Pee tile and on its checkbox, some made well after the sheet's 500 ms fade-in, the tile keeps its unticked look: no lit fill, no strong border, and an empty box. The screen reader still reads "Pee · checkbox" with no checked state. The spec says the tiles are checkboxes the parent ticks. Also, in step 14 tapping Diaper on Home did not open the sheet at once.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 394,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 394,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,650<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,650">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 264,441<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 264,441">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. 👁 watched, 0.6 s after click at 87,565<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 87,565">

12. 👁 watched, 1.1 s after click at 87,565<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 87,565">

13. 👁 watched, 1.6 s after click at 87,565<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 87,565">

14. 👁 watched, 2.1 s after click at 87,565<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 87,565">

**The screen it ended on**, after: click at 87,565

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
