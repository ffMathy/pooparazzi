# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 1:46 PM, with the last wake-up at 1:21 PM, the receipt offered "Expected 1:35 PM" (1:21 + 15 min = 1:36, to the nearest 5 minutes). One tap on it made the time line read "1:35 PM · was 1:46 PM" with Expected picked, and the Lamp now reads "Asleep", 11m, since 1:35 PM.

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

- typed “sleep 3d 13:00 to 3d 13:15; sleep 3d 13…”
- sleeps three days ago: 13:00-13:15 and 13:30-13:45
- sleeps two days ago and yesterday: 13:00-13:15, 13:30-13:45 and 14:00-14:15 on each day
- a sleep today from 40 to 25 minutes ago, ending at 1:21 PM
- a running sleep started at 1:46 PM with Start sleep, moved to 1:35 PM with Expected

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 13:00 to 3d 13:15; sleep 3d 13…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 13:00 to 3d 13:15; sleep 3d 13…” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 956,498<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,498">

5. after: type “sleep 3d 13:00 to 3d 13:15; sleep 3d 13…” at 630,490<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 13:00 to 3d 13:15; sleep 3d 13…” at 630,490">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 1.1 s after click at 159,640<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,640">

8. 👁 watched, 2.1 s after click at 159,640<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,640">

9. 👁 watched, click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,378">

10. after: click at 159,640<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,640">

11. 👁 watched, 0.6 s after click at 97,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 97,592">

12. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 97,592">

13. 👁 watched, 1.6 s after click at 97,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 97,592">

14. 👁 watched, click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 234,647">

15. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 234,647">

16. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 234,647">

17. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 234,647">

**The screen it ended on**, after: click at 97,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
