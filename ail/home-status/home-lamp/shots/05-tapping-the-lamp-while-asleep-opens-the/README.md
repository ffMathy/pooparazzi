# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** Tapping the Lamp opened "Edit sleep" (Today · Sun 27 Dec) with Fell asleep at 5:20 PM, the running sleep's start (logged as Sun 27 Dec 17:20, still running, now 17:40), and Woke up reading "Still asleep" with an "End now" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- typed “at 17:40; sleep 20m to now”
- a new US install with its clock at 17:40 and a sleep started 20 minutes ago (5:20 PM), still running

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “at 17:40; sleep 20m to now” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “at 17:40; sleep 20m to now” at 630,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “at 17:40; sleep 20m to now”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “at 17:40; sleep 20m to now”">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

**The screen it ended on**, after: click at 159,182

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
