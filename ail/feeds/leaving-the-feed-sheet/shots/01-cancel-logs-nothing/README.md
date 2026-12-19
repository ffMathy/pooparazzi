# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After Cancel the sheet was gone: watched screen 1 shows Home with no sheet and the Lamp reading "Last fed" with a dash and "No feeds yet" (the screen reader reads "Last fed, No feeds yet"). The tap on Feed opened the Feed sheet again at once: it is up 0.6 s after the tap, its buttons usable by 0.9 s, with no cooldown.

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

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 85,553">

8. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 85,553">

9. 👁 watched, 0.9 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 85,553">

10. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
