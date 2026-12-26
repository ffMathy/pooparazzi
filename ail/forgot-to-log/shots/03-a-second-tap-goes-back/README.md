# ForgotToLog · a second tap goes back

✅ **Holds.** After the first tap on Expected the sheet read 3:05 PM, was 3:35 PM, with Expected picked. After the second tap the sheet's time reads "3:35 PM" (the time now) with no "was", and "Expected 3:05 PM" is an outlined, unfilled chip with its clock icon and no check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- typed “food 1d 14:30; food 1d 15:00; food 1d 1…”
- feeds at 14:30, 15:00 and 15:30 on each of the two days before today
- feeds at 14:30 and 15:00 three days ago
- Food logged 60 minutes ago (2:35 PM), with the time now 3:35 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,552">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 98,372<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
