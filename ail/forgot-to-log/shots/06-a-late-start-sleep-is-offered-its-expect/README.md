# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After a wake-up at 4:49 PM, the Sleep started receipt offered "Expected 5:05 PM" (15 minutes later, to the nearest 5). One tap on it made the time line read "5:05 PM · was 5:14 PM", and the Lamp reads "Asleep", 9m, since 5:05 PM.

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

- typed “sleep 1d 16:15 to 1d 16:30; sleep 1d 16…”
- sleeps 16:15-16:30, 16:45-17:00 and 17:15-17:30 on each of the two days before today
- sleeps 16:15-16:30 and 16:45-17:00 three days ago
- a sleep today from 40 to 25 minutes before the app was opened, ending at 4:49 PM
- a running sleep started with Start sleep at 5:14 PM, moved to 5:05 PM with Expected

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 16:15 to 1d 16:30; sleep 1d 16…” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 16:15 to 1d 16:30; sleep 1d 16…” at 630,489">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 957,498<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 957,498">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: type “sleep 1d 16:15 to 1d 16:30; sleep 1d 16…” at 630,489<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “sleep 1d 16:15 to 1d 16:30; sleep 1d 16…” at 630,489">

10. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 359,712">

11. 👁 watched, click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,641">

12. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,641">

13. 👁 watched, click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,378">

14. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,378">

15. 👁 watched, click at 97,592<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 97,592">

16. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 97,592">

17. 👁 watched, 2.1 s after click at 97,592<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 97,592">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
