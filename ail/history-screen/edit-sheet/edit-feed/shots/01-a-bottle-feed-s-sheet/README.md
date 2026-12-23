# EditFeed · a bottle feed's sheet

✅ **Holds.** Tapping the Bottle row on yesterday opened "Edit feed" (Yesterday · Tue 22 Dec) with "Type · Optional" and Bottle picked (checked and filled), "Contents · Optional" with Milk and Formula, and "Amount · Optional" ("No amount" with a slider). The only Time block reads "Yesterday" and 11:00 AM.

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
- a Bottle feed yesterday (Tue 22 Dec) at 11:00 AM, with no contents or amount, on a freshly installed US phone

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “bottle 1d 11:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “bottle 1d 11:00” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 204,27">

6. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 204,27">

7. 👁 watched, click at 36,79<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 36,79">

8. 👁 watched, 0.8 s after click at 36,79<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.8 s after click at 36,79">

9. 👁 watched, click at 158,298<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 158,298">

10. 👁 watched, 0.9 s after click at 158,298<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 158,298">

11. 👁 watched, 1.7 s after click at 158,298<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.7 s after click at 158,298">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a bottle feed's sheet: the final screen">
