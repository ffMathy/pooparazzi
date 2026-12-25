# ForecastNotifications · no week to go on, no prediction

✅ **Holds.** On a new install with no week of logs, notifications allowed (On) and a feed logged now with Just the time, the shade opened after a 5 s wait says "No notifications" and shows no "Next feed" or any other notification.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no week to go on, no prediction
Given notifications allowed, and a feed logged now on a new install
Then the shade shows no notification
```

**Test data**

- a new US install with nothing logged beforehand (Logs box empty, + a week off)
- notifications turned on in the system's notification page for the app
- two feeds logged now with Just the time, at 12:52 PM (before notifications were allowed) and 12:53 PM (after)

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

9. after: click at 159,143<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,143">

10. after: click at 281,116<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 281,116">

11. after: click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 53,712">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. after: click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,553">

14. after: click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,641">

15. after: wait 5 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 5 s">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="no week to go on, no prediction: the final screen">
