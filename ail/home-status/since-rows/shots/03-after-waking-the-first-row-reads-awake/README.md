# SinceRows · after waking the first row reads Awake

✅ **Holds.** After Woke up and Done, the first since-row reads "Awake" over "&lt;1m · 4:02 PM", the wake-up's time. The screen reader panel reads it as "Awake less than a minute, since 4:02 PM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- a sleep started at 3:41 PM (moved 20 minutes back from 4:01 PM with -15m, -15m, +5m, +5m), ended with Woke up and Done at 4:02 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 266,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 266,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. after: wait 1.2 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.2 s">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
