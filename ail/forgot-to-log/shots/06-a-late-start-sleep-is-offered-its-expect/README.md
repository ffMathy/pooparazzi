# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** The baby woke at 10:58 PM and Start sleep was tapped at 11:23 PM. The receipt offered "Expected 11:15 PM" (10:58 + 15 min = 11:13, to the nearest 5 minutes). After one tap on it the time line reads "11:15 PM · was 11:23 PM", Expected is picked, and the Lamp reads "Asleep", 8 m, since 11:15 PM.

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

- typed “sleep 1d 22:00 to 1d 22:15; sleep 1d 22…”
- sleeps of 15 minutes at 22:00, 22:30 and 23:00 on each of the two days before today
- sleeps of 15 minutes at 22:00 and 22:30 three days ago
- a sleep today from 40 to 25 minutes ago, ending at 10:58 PM
- a running sleep started at 11:23 PM, moved to 11:15 PM with Expected

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 22:00 to 1d 22:15; sleep 1d 22…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 22:00 to 1d 22:15; sleep 1d 22…” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 957,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: type “sleep 1d 22:00 to 1d 22:15; sleep 1d 22…” at 630,496<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 1d 22:00 to 1d 22:15; sleep 1d 22…” at 630,496">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,641">

10. 👁 watched, click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 359,712">

11. 👁 watched, click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 359,712">

12. 👁 watched, click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,641">

13. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,641">

14. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,641">

15. 👁 watched, click at 159,378<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,378">

16. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,378">

17. 👁 watched, click at 102,592<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 102,592">

18. 👁 watched, 1.1 s after click at 102,592<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 102,592">

19. 👁 watched, 2.1 s after click at 102,592<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 102,592">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
