# EditFeed · a bottle feed's sheet

✅ **Holds.** Tapping the Bottle row on Yesterday · Wed 23 Dec opened "Edit feed". It shows "Type · Optional" with Breast, Bottle and Food, where Bottle is filled and checked, "Contents · Optional" with Milk and Formula, and "Amount · Optional" with "No amount" and a slider. There is a single Time block, reading "Yesterday" and "11:00 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a bottle feed's sheet
Given a Bottle feed yesterday at 11:00 AM
When the parent taps its row on yesterday
Then "Edit feed" opens with "Type · Optional" and Bottle picked, "Contents · Optional" with Milk and Formula, and "Amount · Optional"
And one Time block reads "Yesterday" and 11:00 AM
```

**Test data**

- typed “bottle 1d 11:00”
- a Bottle feed yesterday (Wed 23 Dec) at 11:00 AM, with no contents or amount, on a fresh US install

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “bottle 1d 11:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “bottle 1d 11:00” at 630,490">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 204,27">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 36,78<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 36,78">

9. 👁 watched, 0.6 s after click at 159,298<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,298">

10. 👁 watched, 1.1 s after click at 159,298<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,298">

11. 👁 watched, 1.6 s after click at 159,298<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,298">

12. 👁 watched, 2.1 s after click at 159,298<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,298">

**The screen it ended on**, after: click at 159,298

<img src="final.png" width="512" alt="a bottle feed's sheet: the final screen">
