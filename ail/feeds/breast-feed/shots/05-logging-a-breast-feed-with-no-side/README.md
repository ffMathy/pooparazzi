# BreastFeed · logging a breast feed with no side

✅ **Holds.** With the Breast step at 7:10 AM, both sides unticked and the order reading "No side", one tap on Log feed closed the sheet. The Lamp reads "Last fed" over "just now", with "7:10 AM · Breast" under it, and Today shows 1 feed. Note: on an earlier try after a separate fresh install, a tap at the same point logged no feed (the Lamp stayed at "No feeds yet"). The cause wasn't established; the tap may have missed the button. The redo, tapped after checking the step had settled, logged the feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a new US install with no feeds, onboarding and the welcome tour skipped
- one breast feed at 7:10 AM with no side ticked, logged through the Feed sheet

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,552">

7. after: click at 160,431<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,431">

8. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 234,648">

9. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 234,648">

10. 👁 watched, click at 204,26<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 204,26">

11. after: click at 234,648<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,648">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,429">

14. after: click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,23">

15. after: click at 85,552<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 85,552">

16. after: click at 160,431<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,431">

17. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 234,648">

18. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 234,648">

19. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 234,648">

20. 👁 watched, 4.1 s after click at 234,648<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
