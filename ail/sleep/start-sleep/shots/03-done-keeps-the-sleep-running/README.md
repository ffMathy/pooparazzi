# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done once, the "Sleep started" receipt closed and Home shows with no sheet or scrim. The sleep button still reads "Woke up" (spoken "Woke up, end sleep · Asleep since 1:43 AM"), and the Lamp reads "Asleep", 1m, since 1:43 AM.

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

- a fresh US install with onboarding skipped and no earlier logs
- a sleep started now (1:43 AM) by tapping Start sleep on Home

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 159,429">

5. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,429">

6. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 159,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 288,23">

9. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 288,23">

10. 👁 watched, click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,641">

11. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,641">

12. 👁 watched, click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,378">

13. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,378">

14. 👁 watched, click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 234,647">

15. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 234,647">

16. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 234,647">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
