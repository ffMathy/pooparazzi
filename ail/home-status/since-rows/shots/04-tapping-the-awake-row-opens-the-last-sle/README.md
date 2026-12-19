# SinceRows · tapping the Awake row opens the last sleep

✅ **Holds.** Tapping the Awake row opened "Edit sleep" (Today · Sat 19 Dec). It shows Fell asleep 3:42 PM, the sleep's start, which I set 20 minutes back. It shows Woke up 4:03 PM, the end logged with Woke up and Done. Duration reads 21m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- a sleep started at 3:42 PM (set back 20 minutes with −15m and −5m), ended with Woke up and Done at 4:03 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 383,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 383,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,592">

7. after: click at 195,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,592">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

**The screen it ended on**, after: click at 160,310

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
