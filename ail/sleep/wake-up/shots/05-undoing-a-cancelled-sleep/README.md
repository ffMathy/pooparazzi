# WakeUp · undoing a cancelled sleep

✅ **Holds.** After tapping Undo on the "Sleep cancelled" receipt, the notice reads "Undone". The Lamp reads "Asleep" since 6:31 PM, the start of the cancelled sleep, so the sleep runs again from its start. The sleep button reads "Woke up", and the screen reader reads it as "Woke up, end sleep · Asleep since 6:31 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a fresh US install with onboarding skipped, a sleep started at 6:31 PM, its receipt closed with Done, then ended with Woke up within a minute (Sleep cancelled)

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,641">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 160,429<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,429">

11. after: click at 288,22<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 288,22">

12. after: click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,641">

13. after: click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 233,647">

14. after: click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,641">

**The screen it ended on**, after: click at 263,589

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
