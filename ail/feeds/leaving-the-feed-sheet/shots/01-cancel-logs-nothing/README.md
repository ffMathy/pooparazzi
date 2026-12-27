# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** Tapping Cancel closed the Feed sheet, and Home's Lamp still read "No feeds yet" with 0 feeds. The next tap on Feed opened the sheet again ("Feed 5:17 PM" with Breast, Bottle, Food and Just the time), and the dimmed Lamp behind it still reads "No feeds yet".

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

- a fresh US install with nothing logged, with the baby step and the welcome tour skipped

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,453">

3. 👁 watched, 3.1 s after click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 356,712">

4. 👁 watched, 6.1 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 356,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

8. after: click at 86,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,553">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

**The screen it ended on**, after: click at 86,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
