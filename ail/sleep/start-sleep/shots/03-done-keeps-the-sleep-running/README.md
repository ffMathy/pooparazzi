# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done on the fresh "Sleep started" receipt, the receipt is gone and Home shows again. The sleep button still reads "Woke up" and the Lamp shows "Asleep" "just now" since 2:11 PM, so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: done keeps the sleep running
Given the receipt of a sleep started now
When the parent taps Done
Then the receipt closes
And the sleep button still reads "Woke up"
```

**Test data**

- a sleep started at 2:11 PM on a freshly reset US install, still running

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

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

10. after: click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,641">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
