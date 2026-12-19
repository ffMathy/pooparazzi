# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** Tapping the Lamp while the sleep runs opened "Edit sleep". Fell asleep reads 10:27 AM, the start set about 20 minutes earlier (the sheet shows Duration 21m). Woke up reads "Still asleep" with an "End now" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- a sleep started from Home, its start moved back to 10:27 AM (about 20 minutes before now)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 60,614<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 60,614">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 195,591<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,591">

6. after: click at 266,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 266,591">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

**The screen it ended on**, after: click at 159,180

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
