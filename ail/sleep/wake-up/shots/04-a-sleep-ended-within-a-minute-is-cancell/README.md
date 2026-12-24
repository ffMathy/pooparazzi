# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After tapping Woke up within a minute of the start, the receipt reads "Sleep cancelled" over "Slept &lt;1m" with Undo and Done; it shows no nudges (−15m, −10m, −5m, +5m) and no Edit; the sleep button behind it is listed by the screen reader as "Start sleep · button".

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

- a fresh US install with no logs, baby page and intro skipped, notifications not allowed
- a sleep started at 9:59 AM, its receipt closed with Done, ended with Woke up a few seconds later

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 710,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 710,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

**The screen it ended on**, after: scroll down at 600,120

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
