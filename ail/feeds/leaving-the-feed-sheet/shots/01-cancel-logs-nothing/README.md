# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** With the Feed sheet open at 9:49 PM, tapping Cancel closed it and the Lamp still read "No feeds yet". The next tap on Feed opened the sheet again, already showing 0.6 s after the tap (Feed, 9:49 PM, with Breast, Bottle, Food and Just the time), and the Lamp dimmed behind it still reads "No feeds yet".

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

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 288,23">

10. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 288,23">

11. 👁 watched, click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 85,553">

12. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 85,553">

13. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 85,553">

14. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 85,553">

15. 👁 watched, click at 265,323<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 265,323">

16. 👁 watched, 0.6 s after click at 265,323<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 265,323">

17. 👁 watched, 1.1 s after click at 265,323<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 265,323">

18. 👁 watched, click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 85,553">

19. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 85,553">

20. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 85,553">

21. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 85,553">

22. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 85,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
