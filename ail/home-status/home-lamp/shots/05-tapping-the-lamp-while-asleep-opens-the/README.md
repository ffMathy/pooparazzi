# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** Tapping the Lamp opened "Edit sleep" with Fell asleep at 1:04 PM (Today), the start of the sleep logged as "Wed 23 Dec 13:04, still running" at 13:24, and Woke up reads "Still asleep" with an "End now" button.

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
- a running sleep that started 20 minutes ago (Wed 23 Dec 13:04, now 13:24), logged on a new US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 159,180

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
