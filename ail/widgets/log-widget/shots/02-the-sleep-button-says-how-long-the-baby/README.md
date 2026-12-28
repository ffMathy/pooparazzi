# LogWidget · the sleep button says how long the baby has slept

✅ **Holds.** With the sleep started at 9:29 PM (after the 15 minute nudge) and the phone's clock at 9:45 PM, the 4×2 widget's sleep button reads "Woke up" over "16m", and the screen reader list speaks it as "Woke up, end sleep, Asleep 16m".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button says how long the baby has slept
Given a 4×2 widget, and a sleep started on Home and nudged 15 minutes back
Then the widget's sleep button reads "Woke up" over how long the baby has slept in clock minutes ("16m" from 7:05 PM to 7:21 PM)
And it is spoken "Woke up, end sleep, Asleep" and that duration
```

**Test data**

- a sleep started on Home at 9:44 PM and nudged 15 minutes back to 9:29 PM, still running

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 102,390<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 102,390">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,27">

7. after: click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,641">

8. after: click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,378">

9. after: click at 52,592<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,592">

10. after: click at 234,648<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 234,648">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="the sleep button says how long the baby has slept: the final screen">
