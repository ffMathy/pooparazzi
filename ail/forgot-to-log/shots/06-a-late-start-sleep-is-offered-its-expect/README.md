# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 2:28 AM, with the last sleep ended at about 2:03 AM, the receipt offered "Expected 2:20 AM" (15 minutes after the wake-up is 2:18, 2:20 to the nearest 5 minutes). One tap on it moved the start: the time line reads "2:20 AM · was 2:28 AM", Expected is picked with a check, and the Lamp reads "Asleep", 8m, since 2:20 AM.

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

- typed “sleep 3d 01:30 to 3d 01:45; sleep 3d 02…”
- sleeps 3 days ago: 01:30 to 01:45 and 02:00 to 02:15
- sleeps 2 days ago: 01:30 to 01:45, 02:00 to 02:15 and 02:30 to 02:45
- sleeps 1 day ago: 01:30 to 01:45, 02:00 to 02:15 and 02:30 to 02:45
- a sleep today from 40 to 25 minutes ago (woke at about 2:03 AM)
- a running sleep started with Start sleep at 2:28 AM, moved to 2:20 AM by Expected

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 01:30 to 3d 01:45; sleep 3d 02…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 01:30 to 3d 01:45; sleep 3d 02…” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 956,497<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 956,497">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: type “sleep 3d 01:30 to 3d 01:45; sleep 3d 02…” at 630,496<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “sleep 3d 01:30 to 3d 01:45; sleep 3d 02…” at 630,496">

10. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.2 s after click at 359,712">

11. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.2 s after click at 359,712">

12. 👁 watched, click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,641">

13. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,641">

14. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,641">

15. 👁 watched, click at 159,378<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,378">

16. after: click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 359,712">

17. 👁 watched, 0.6 s after click at 98,592<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 98,592">

18. 👁 watched, 1.1 s after click at 98,592<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 98,592">

19. 👁 watched, 1.6 s after click at 98,592<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 98,592">

20. 👁 watched, 2.1 s after click at 98,592<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 98,592">

**The screen it ended on**, after: click at 98,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
