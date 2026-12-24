# ForgotToLog · a second tap goes back

✅ **Holds.** After the first tap on Expected the sheet read 3:10 PM, was 3:40 PM, with Expected picked. After the second tap the sheet's time reads "3:40 PM" (the time now) with no "was", and the "Expected 3:10 PM" chip is outlined, unfilled and shows its clock icon rather than a check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- typed “food 1d 14:00; food 1d 14:30; food 1d 1…”
- Food logged at 14:00, 14:30 and 15:00 on each of the two days before today (Wed 23 and Tue 22 Dec)
- Food logged at 14:00 and 14:30 three days ago (Mon 21 Dec)
- Food logged an hour ago (2:40 PM, with the phone's time at 3:40 PM)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 14:00; food 1d 14:30; food 1d 1…” at 630,496">

5. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.7 s after click at 359,712">

6. 👁 watched, click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,552">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 0.6 s after click at 98,372<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 98,372">

9. 👁 watched, 1.1 s after click at 98,372<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 98,372">

10. after: click at 98,372<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 98,372">

11. 👁 watched, 0.6 s after click at 98,372<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 98,372">

12. 👁 watched, 1.1 s after click at 98,372<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
