# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After Cancel the sheet had closed: watched screen 1 shows Home with no sheet and the Lamp reading "Last fed — No feeds yet". Tapping Feed then opened the Feed sheet ("Feed 2:21 PM", with Cancel, Breast, Bottle, Food and Just the time) by 0.7 s, with no cooldown blocking it. The screen now still shows that sheet over a Lamp reading "No feeds yet".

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

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. 👁 watched, 0.5 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.5 s after click at 85,553">

9. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.7 s after click at 85,553">

10. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1 s after click at 85,553">

11. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 85,553">

12. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
