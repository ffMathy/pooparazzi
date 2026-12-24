# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** One tap on the Lamp opened "Edit sleep": Fell asleep shows Today, 2:10 AM, which is the logged start (sleep Thu 24 Dec 02:10, still running, now 02:30), and Woke up reads "Still asleep" with an "End now" button.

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
- a running sleep that started 20 minutes ago (Thu 24 Dec 2:10 AM, now 2:30 AM), on a new US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,490">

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
