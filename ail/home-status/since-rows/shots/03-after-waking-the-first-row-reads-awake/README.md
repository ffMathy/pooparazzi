# SinceRows · after waking the first row reads Awake

✅ **Holds.** After Woke up and Done, the first row reads "Awake" over "&lt;1m · 7:38 PM" (the wake-up's time, still within its minute), and the screen reader panel reads it as "Awake less than a minute, since 7:38 PM".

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
- a sleep started 20 minutes ago (7:18 PM), ended with Woke up and Done at 7:38 PM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

**The screen it ended on**, after: click at 234,649

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
