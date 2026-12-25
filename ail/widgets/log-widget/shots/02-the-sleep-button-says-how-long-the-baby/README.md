# LogWidget · the sleep button says how long the baby has slept

✅ **Holds.** With the sleep running since 5:22 PM and the phone's clock at 5:37 PM, the 4×2 widget's sleep button reads "Woke up" over "15m", the clock minutes slept, and the screen reader list says "Woke up, end sleep, Asleep 15m" for it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button says how long the baby has slept
Given a 4×2 widget, and a sleep started on Home and nudged 15 minutes back
Then the widget's sleep button reads "Woke up" over how long the baby has slept in clock minutes ("16m" from 7:05 PM to 7:21 PM)
And it is spoken "Woke up, end sleep, Asleep" and that duration
```

**Test data**

- a sleep started on Home at 5:37 PM and nudged 15 minutes back to 5:22 PM, still running

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 102,390<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 102,390">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: click at 159,378<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,378">

5. after: click at 52,592<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,592">

6. after: click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,647">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="the sleep button says how long the baby has slept: the final screen">
