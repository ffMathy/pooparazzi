# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 2:25 AM, with the last wake-up at 2:00 AM, the receipt offered "Expected 2:15 AM", 15 minutes after the wake-up. One tap on it picked it (check shown), the time line reads "2:15 AM · was 2:25 AM", and the Lamp reads "Asleep", 11 m, since 2:15 AM.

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

- typed “sleep 1d 01:30 to 1d 01:45; sleep 1d 02…”
- sleeps of 15 minutes with 15 minutes awake between them: 1 day ago at 01:30, 02:00 and 02:30
- the same 2 days ago at 01:30, 02:00 and 02:30
- two sleeps 3 days ago at 01:45 and 02:15, 15 minutes each
- a sleep today from 40 to 25 minutes ago, ending at 2:00 AM
- a running sleep started with Start sleep at 2:25 AM, moved to 2:15 AM with Expected

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 01:30 to 1d 01:45; sleep 1d 02…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 01:30 to 1d 01:45; sleep 1d 02…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,497">

5. after: type “sleep 1d 01:30 to 1d 01:45; sleep 1d 02…” at 630,496<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 1d 01:30 to 1d 01:45; sleep 1d 02…” at 630,496">

6. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.7 s after click at 359,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,378">

12. 👁 watched, click at 98,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 98,592">

13. 👁 watched, 1.1 s after click at 98,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 98,592">

14. 👁 watched, 2.1 s after click at 98,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 98,592">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
