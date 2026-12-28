# SinceRows · after waking the first row reads Awake

✅ **Holds.** After Woke up and Done at 5:45 PM, the first row reads "Awake" over "&lt;1m · 5:45 PM", and the screen reader list reads "Awake less than a minute, since 5:45 PM" (button), matching the wake-up's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- typed “sleep 20m to now”
- a sleep started 20 minutes before now (5:25 PM), ended with Woke up and Done at 5:45 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 600,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 600,451">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “sleep 20m to now” at 600,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 600,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: wait 0.7 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.7 s">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

9. after: click at 357,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 357,712">

10. after: click at 680,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 680,712">

11. after: click at 784,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
