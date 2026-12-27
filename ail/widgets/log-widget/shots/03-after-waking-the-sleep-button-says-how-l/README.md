# LogWidget · after waking the sleep button says how long the baby is awake

✅ **Holds.** After Woke up was tapped on the 4×2 widget (358 × 208), its receipt says "Woke up at 2:01 AM" and the clock still shows 2:01 AM. The sleep button reads "Start sleep" over "&lt;1m", and the screen reader list reads "Start sleep, Awake &lt;1m · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the sleep button says how long the baby is awake
Given a 4×2 widget, and a sleep that has just ended on the widget
Then the sleep button reads "Start sleep" over the clock minutes since the wake-up ("<1m" within its minute), spoken "Start sleep, Awake" and that duration
```

**Test data**

- a running sleep, ended at 2:01 AM by tapping Woke up on the 4×2 widget

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 252,164">

3. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 252,164">

4. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 252,164">

5. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 252,164">

6. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 252,164">

7. 👁 watched, 3.1 s after click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 252,164">

**The screen it ended on**, after: click at 252,164

<img src="final.png" width="512" alt="after waking the sleep button says how long the baby is awake: the final screen">
