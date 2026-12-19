# EditFeed · a bottle feed's sheet

✅ **Holds.** Tapping the 11:00 AM Bottle row on yesterday opened "Edit feed" (Yesterday · Fri 18 Dec). It shows "Type · Optional" with Breast | Bottle | Food, and Bottle is picked with a check. It also shows "Contents · Optional" with Milk and Formula, and "Amount · Optional" with "No amount" and a slider. There is a single Time block, with the day reading "Yesterday" and the time 11:00 AM.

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

- a Bottle feed logged today, then moved to yesterday at 11:00 AM through its edit sheet

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 160,503<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,503">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

7. after: click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 263,539">

8. after: click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 204,26">

9. after: click at 159,297<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,297">

10. after: click at 259,202<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 259,202">

11. after: click at 237,288<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 237,288">

12. after: click at 128,256<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 128,256">

13. after: click at 117,162<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 117,162">

14. after: click at 159,151<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,151">

15. after: click at 252,50<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 252,50">

16. after: click at 250,377<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,377">

17. after: click at 233,614<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,614">

18. after: click at 36,78<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 36,78">

**The screen it ended on**, after: click at 159,297

<img src="final.png" width="512" alt="a bottle feed's sheet: the final screen">
