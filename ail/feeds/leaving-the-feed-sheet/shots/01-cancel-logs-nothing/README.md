# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** With the Feed sheet freshly open, one tap on Cancel closed it and Home's Lamp still read "No feeds yet". Tapping Feed right after opened the Feed sheet again (seen on the first watched screen, 0.6 s after the tap), now showing "Feed 12:56 PM" with the Lamp behind it still reading "No feeds yet".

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

- nothing typed or made beyond what the steps below show

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 86,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 86,553">

5. after: click at 265,513<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 265,513">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 86,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 86,553">

8. 👁 watched, 1.1 s after click at 86,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 86,553">

9. 👁 watched, 1.6 s after click at 86,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 86,553">

10. 👁 watched, click at 265,322<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 265,322">

11. 👁 watched, 0.6 s after click at 265,322<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 265,322">

12. 👁 watched, 1.1 s after click at 265,322<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 265,322">

13. 👁 watched, click at 86,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 86,553">

14. 👁 watched, 0.6 s after click at 86,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 86,553">

15. 👁 watched, 1.1 s after click at 86,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 86,553">

16. 👁 watched, 1.6 s after click at 86,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 86,553">

17. 👁 watched, 2.1 s after click at 86,553<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 86,553">

**The screen it ended on**, after: click at 86,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
