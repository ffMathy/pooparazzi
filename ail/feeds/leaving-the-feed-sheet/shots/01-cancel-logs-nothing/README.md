# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** With the Feed sheet open, tapping Cancel closed it and Home showed the Lamp still reading "No feeds yet". Tapping Feed right after opened the Feed sheet again (Feed, 4:13 AM, with Breast, Bottle, Food and Just the time), already open on the first watched screen 0.6 s after the tap, and the Lamp behind it still reads "No feeds yet".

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

- a fresh install (New: US) with no feeds logged, with the baby onboarding and the welcome tour skipped

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 288,23">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, click at 265,323<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 265,323">

13. 👁 watched, 0.6 s after click at 265,323<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 265,323">

14. 👁 watched, 1.1 s after click at 265,323<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 265,323">

15. 👁 watched, click at 85,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 85,553">

16. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 85,553">

17. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 85,553">

18. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
