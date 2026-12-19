# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** After tapping the Lamp while asleep (the Lamp is read as "Asleep, 20 minutes, since 8:47 PM"), the "Edit sleep" sheet is open. Fell asleep shows 8:47 PM, the sleep's start. Woke up reads "Still asleep" with an "End now" button. Duration is 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- a sleep started from Home, then its start moved back 20 minutes to 8:47 PM in its edit sheet and saved, so it was still running

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 60,614<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 60,614">

3. after: click at 160,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,641">

4. after: click at 52,591<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,591">

5. after: click at 196,591<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 196,591">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
