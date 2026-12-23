# StartSleep · starting a sleep

✅ **Holds.** After one tap on Start sleep at 4:32 PM the receipt read "Sleep started" over "4:32 PM" with Undo, the nudges −15m, −10m, −5m and +5m, then Edit and Done. +5m was dimmed and tapping it changed nothing (still 4:32 PM, no "was"). The Lamp read "Asleep", "just now", since 4:32 PM while the minute hadn't turned (now "1m" since 4:32 PM), and the sleep button reads "Woke up".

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

- a fresh US install with onboarding skipped, baby awake with no logs
- a sleep started at 4:32 PM by tapping Start sleep, still running

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,641">

6. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,641">

7. 👁 watched, click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,378">

8. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 159,378">

9. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,378">

10. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 159,378">

11. 👁 watched, scroll down at 600,130<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 600,130">

12. after: click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,641">

13. 👁 watched, 0.6 s after click at 267,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 267,592">

14. 👁 watched, click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 234,647">

15. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 234,647">

16. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 234,647">

17. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 234,647">

**The screen it ended on**, after: click at 267,592

<img src="final.png" width="512" alt="starting a sleep: the final screen">
