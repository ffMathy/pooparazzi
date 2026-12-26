# LogWidget · the sleep button says how long the baby has slept

✅ **Holds.** The 4×2 widget's sleep button reads "Woke up" over "15m", which matches the clock minutes from the nudged start at 7:54 AM to 8:09 AM now, and the screen reader list says "Woke up, end sleep, Asleep 15m · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button says how long the baby has slept
Given a 4×2 widget, and a sleep started on Home and nudged 15 minutes back
Then the widget's sleep button reads "Woke up" over how long the baby has slept in clock minutes ("16m" from 7:05 PM to 7:21 PM)
And it is spoken "Woke up, end sleep, Asleep" and that duration
```

**Test data**

- a running sleep started on Home at 8:09 AM and nudged 15 minutes back to 7:54 AM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 102,390<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 102,390">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 159,378<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,378">

6. after: click at 52,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,592">

7. after: click at 234,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 234,647">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="the sleep button says how long the baby has slept: the final screen">
