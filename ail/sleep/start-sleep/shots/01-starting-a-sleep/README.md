# StartSleep · starting a sleep

✅ **Holds.** After one tap on Start sleep the receipt reads "Sleep started" over 2:58 PM (the time now) with Undo; it offers −15m, −10m, −5m, +5m, then Edit and Done; +5m is dimmed and the screen reader list says "5 minutes later · button, disabled"; the sleep button behind the sheet is read as "Woke up, end sleep" in the screen reader list; the Lamp reads "Asleep", "just now", since 2:58 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- a freshly installed app (New: US) with onboarding skipped and the baby awake, nothing logged
- a sleep started at 2:58 PM by tapping Start sleep

**Steps** (15)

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

8. 👁 watched, click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,641">

9. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,641">

10. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,378">

13. 👁 watched, scroll down at 600,130<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, scroll down at 600,130">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. after: scroll up at 600,130<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll up at 600,130">

**The screen it ended on**, after: scroll down at 600,130

<img src="final.png" width="512" alt="starting a sleep: the final screen">
