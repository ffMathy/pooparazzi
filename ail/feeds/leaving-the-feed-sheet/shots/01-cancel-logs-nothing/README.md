# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After one tap on Cancel the Feed sheet closed and the Lamp on Home still read "No feeds yet". The next tap on Feed opened the sheet again at once: it was up 0.6 s after the tap, showing "Feed 7:12 PM" with Breast, Bottle, Food and Just the time, and the dimmed Lamp behind it still reads "No feeds yet".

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

- a freshly installed app (New: US) with nothing logged, onboarding and the welcome tour skipped

**Steps** (12)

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

7. 👁 watched, 0.6 s after click at 265,323<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 265,323">

8. 👁 watched, 1.1 s after click at 265,323<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 265,323">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: click at 265,323

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
