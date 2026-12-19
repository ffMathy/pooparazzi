# WakeUp · a sleep ended within a minute is cancelled

❌ **Does not hold.** After tapping Woke up a few seconds into the sleep, the receipt reads "Sleep cancelled" over "Slept &lt;1m" with no nudges or Edit, and the sleep button reads "Start sleep". But Undo and Done are both disabled: the screen reader reads "Undo · button, disabled" and "Done · button, disabled", and Done is greyed out. They stayed disabled for over 2 s. The scenario says the receipt comes "with Undo and Done", which can't be used here. The app also shows "Couldn't save · Tap to retry", and Home's Lamp reads "Asleep · Already asleep since 9:58 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep ended within a minute is cancelled
Given a sleep started a few seconds ago, its receipt closed with Done
When the parent taps Woke up
Then the receipt reads "Sleep cancelled" over "Slept <1m", with Undo and Done
And it offers no nudges and no Edit
And the sleep button reads "Start sleep"
```

**Test data**

- a sleep started from Home with Start sleep, its "Sleep started" receipt closed with Done, then ended with Woke up a few seconds later

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,641">

10. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,641">

11. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,641">

12. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
