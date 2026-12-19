# SinceRows · after waking the first row reads Awake

✅ **Holds.** The first row reads "Awake" over "&lt;1m · 9:10 PM" (the wake-up's time, still within its minute). TalkBack reads it as "Awake less than a minute, since 9:10 PM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- a sleep started at 8:49 PM (moved 20 minutes earlier), ended with Woke up and Done at 9:10 PM, on a fresh US install

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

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

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
