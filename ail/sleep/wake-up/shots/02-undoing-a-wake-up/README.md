# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the "Woke up" receipt (1:07 PM · Slept 20m), the notice reads "Undone", the Lamp reads "Asleep" 20m since 12:47 PM (the sleep's start 20 minutes before 1:07 PM), and the sleep button reads "Woke up". The Lamp and button still read so after the notice went away.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent taps Undo on its receipt
Then the notice reads "Undone"
And the sleep runs again: the Lamp reads "Asleep" since its start 20 minutes ago, and the sleep button "Woke up"
```

**Test data**

- a running sleep that started 20 minutes ago (12:47 PM, now 1:07 PM), logged with New: US
- that sleep ended with Woke up at 1:07 PM (Slept 20m), then undone

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.4 s after click at 264,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after click at 264,540">

5. 👁 watched, 0.7 s after click at 264,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 264,540">

6. 👁 watched, 1 s after click at 264,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1 s after click at 264,540">

7. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 264,540">

8. 👁 watched, 1.6 s after click at 264,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 264,540">

9. 👁 watched, 1.9 s after click at 264,540<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.9 s after click at 264,540">

10. 👁 watched, 2.2 s after click at 264,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 264,540">

11. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.5 s after click at 264,540">

12. 👁 watched, 2.8 s after click at 264,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.8 s after click at 264,540">

13. 👁 watched, 3.1 s after click at 264,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
