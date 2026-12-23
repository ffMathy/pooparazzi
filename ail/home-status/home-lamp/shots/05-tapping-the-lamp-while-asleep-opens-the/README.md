# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** Tapping the Lamp once opened "Edit sleep" with Fell asleep at Today 4:59 PM, the logged start of the sleep (16:59, 20 minutes before 17:19), and Woke up reading "Still asleep" with an "End now" button; Duration reads 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- typed “sleep 20m to now”
- a running sleep that started 20 minutes ago (Wed 23 Dec 16:59, now 17:19), on a new US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,496">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 159,182<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,182">

8. 👁 watched, 1.1 s after click at 159,182<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,182">

9. 👁 watched, 2.1 s after click at 159,182<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,182">

10. 👁 watched, 3.1 s after click at 159,182<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,182">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
