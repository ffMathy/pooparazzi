# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the 'Woke up' receipt, the notice 'Undone' shows under the Lamp for about two seconds (watched screens 1–5). The Lamp reads 'Asleep · 21 m · since 12:56 PM', the sleep's original start. The sleep button reads 'Woke up' again.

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

- a sleep started from Home and nudged −15m and −5m on its receipt so it began at 12:56 PM, ended with Woke up, then undone

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 195,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. 👁 watched, 0.5 s after click at 263,540<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 263,540">

11. 👁 watched, 0.9 s after click at 263,540<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 263,540">

12. 👁 watched, 1.3 s after click at 263,540<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 263,540">

13. 👁 watched, 1.7 s after click at 263,540<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 263,540">

14. 👁 watched, 2.1 s after click at 263,540<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 263,540">

15. 👁 watched, 2.5 s after click at 263,540<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.5 s after click at 263,540">

16. 👁 watched, 2.9 s after click at 263,540<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.9 s after click at 263,540">

**The screen it ended on**, after: click at 263,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
