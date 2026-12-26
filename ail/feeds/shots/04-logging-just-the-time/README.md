# Feeds · logging just the time

✅ **Holds.** After tapping Just the time, the Feed sheet closed back to Home, and the Lamp reads "Last fed" over "just now" with "9:31 PM" (the time the sheet was stamped) and no type; the screen reader line says "Last feed, just now, at 9:31 PM", also with no type.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time
Given the Feed sheet opened now
When the parent taps Just the time
Then the sheet closes, and the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and no type
```

**Test data**

- a fresh US install with baby setup and welcome tour skipped
- one feed with no type, logged at 9:31 PM with Just the time

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 85,553">

9. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 85,553">

10. 👁 watched, click at 137,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 137,641">

11. 👁 watched, 1.1 s after click at 137,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 137,641">

12. 👁 watched, 2.1 s after click at 137,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 137,641">

13. 👁 watched, 3.1 s after click at 137,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 137,641">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="logging just the time: the final screen">
