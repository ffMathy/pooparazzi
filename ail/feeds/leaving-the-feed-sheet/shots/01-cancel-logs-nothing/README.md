# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** Tapping Cancel closed the Feed sheet and the Lamp still read "No feeds yet". Tapping Feed again opened the sheet at once (it shows "Feed 5:05 PM" 0.4 s after the tap), and the Lamp behind it still reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Feed sheet opened now
When the parent taps Cancel
Then the sheet closes and the Lamp still reads "No feeds yet"
And Feed opens the sheet again at once
```

**Test data**

- a freshly installed US app with onboarding skipped and no feeds logged

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,23">

10. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 85,553">

13. 👁 watched, click at 265,322<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 265,322">

14. 👁 watched, 0.3 s after click at 265,322<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.3 s after click at 265,322">

15. 👁 watched, 0.6 s after click at 265,322<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 265,322">

16. 👁 watched, 0.9 s after click at 265,322<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 265,322">

17. 👁 watched, click at 85,553<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 85,553">

18. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.4 s after click at 85,553">

19. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 85,553">

20. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1 s after click at 85,553">

21. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.3 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
