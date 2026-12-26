# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After the wake-up at 4:59 PM, the Sleep started receipt offered "Expected 5:15 PM" (15 minutes later, to the nearest 5). After one tap on it, the time line reads "5:15 PM · was 5:24 PM", with 5:24 PM the time now, Expected is checked, and the Lamp reads "Asleep" 10m, since 5:15 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a late Start sleep is offered its expected start
Given sleeps of 15 minutes with 15 minutes awake between them at about this time of day, three on each of the two days before today and two on the day before those, and a sleep today that ended 25 minutes ago
When the parent taps Start sleep
Then the receipt offers "Expected" with the time 15 minutes after that wake-up, to the nearest 5 minutes
And a tap on it moves the sleep's start there: the time line reads it followed by "was" and the time now, and the Lamp reads "Asleep" since then
```

**Test data**

- typed “sleep 1d 16:30 to 1d 16:45; sleep 1d 17…”
- sleeps 1 day ago and 2 days ago: 16:30 to 16:45, 17:00 to 17:15 and 17:30 to 17:45 on each day
- sleeps 3 days ago: 16:30 to 16:45 and 17:00 to 17:15
- a sleep today from 40 to 25 minutes ago (ended 4:59 PM)
- a sleep started at 5:24 PM with Start sleep, moved to 5:15 PM with Expected

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 16:30 to 1d 16:45; sleep 1d 17…” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 16:30 to 1d 16:45; sleep 1d 17…” at 620,490">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 956,497<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 956,497">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: type “sleep 1d 16:30 to 1d 16:45; sleep 1d 17…” at 620,490<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “sleep 1d 16:30 to 1d 16:45; sleep 1d 17…” at 620,490">

8. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.7 s after click at 359,712">

9. 👁 watched, click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,641">

10. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,641">

11. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,641">

12. 👁 watched, click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,378">

13. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,378">

14. 👁 watched, click at 97,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 97,592">

15. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 97,592">

16. 👁 watched, 2.1 s after click at 97,592<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 97,592">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
