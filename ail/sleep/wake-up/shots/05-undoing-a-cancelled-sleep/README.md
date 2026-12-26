# WakeUp · undoing a cancelled sleep

✅ **Holds.** After tapping Undo on the "Sleep cancelled" receipt, the notice read "Undone", the Lamp reads "Asleep", just now, since 3:56 AM (the sleep's original start), and the sleep button reads "Woke up" ("Woke up, end sleep · Asleep since 3:56 AM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a fresh US app with no logs, onboarding skipped
- a sleep started at 3:56 AM, its receipt closed with Done, then cancelled by tapping Woke up within a minute

**Steps** (15)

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

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: click at 159,422<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,422">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 0.6 s after click at 264,589<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 264,589">

11. 👁 watched, 1.1 s after click at 264,589<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 264,589">

12. 👁 watched, 1.6 s after click at 264,589<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 264,589">

13. 👁 watched, 2.1 s after click at 264,589<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 264,589">

14. 👁 watched, 2.6 s after click at 264,589<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 264,589">

15. 👁 watched, 3.1 s after click at 264,589<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 264,589">

**The screen it ended on**, after: click at 264,589

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
