# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** Tapping Diaper during a sleep that began at 8:15 PM opened the Diaper sheet (8:36 PM). Right under its nudges (−15m, −10m, −5m, +5m), the sheet reads "Woke up will be logged too". The sleep was set 20 minutes back and shows 21m now only because a minute went by while setting it up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Diaper sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Diaper
Then the Diaper sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a running sleep started from Home, its start moved back to 8:15 PM (20 minutes before the phone's 8:35 PM)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 26,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,26">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 159,641">

7. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,641">

8. 👁 watched, click at 53,592<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 53,592">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. after: click at 266,591<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 266,591">

11. after: click at 266,591<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 266,591">

12. after: click at 195,591<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 195,591">

13. after: click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 233,647">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="the Diaper sheet says the sleep will end: the final screen">
