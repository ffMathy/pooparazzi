# WatchTime · turning the crown on logged opens time

✅ **Holds.** After turning the crown on Logged (plain diaper logged just now, at 8:30 PM), Time opened and reads "Diaper" over "8:30 PM", the diaper's time, with −5m, +5m (disabled) and Done; the screen reader reads "Diaper, 8:30 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a plain diaper change (nothing ticked) logged on the watch at 8:29 PM, whose Logged closed before the crown was turned
- a plain diaper change (nothing ticked) logged on the watch at 8:30 PM, the one whose Logged the crown was turned on
- the test clock slowed to 0.85 s a step so that Logged stayed open long enough

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 227,496<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,496">

6. 👁 watched, 0.5 s after click at 227,496<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,496">

7. 👁 watched, 0.9 s after click at 227,496<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,496">

8. 👁 watched, 1.3 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,496">

9. after: click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,376">

10. 👁 watched, 0.5 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after scroll down at 227,345">

11. 👁 watched, 0.9 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after scroll down at 227,345">

12. 👁 watched, click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 840,712">

13. after: scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 227,345">

14. after: click at 227,376<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,376">

15. after: click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,496">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
