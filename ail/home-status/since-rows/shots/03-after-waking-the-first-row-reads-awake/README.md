# SinceRows · after waking the first row reads Awake

✅ **Holds.** Home's first since-row reads "Awake" over "&lt;1m · 7:21 PM". 7:21 PM is the wake-up time: the sleep ran from 19:01 and was ended with Woke up and Done at 19:21. The screen reader reads that row as "Awake less than a minute, since 7:21 PM · button".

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
- a fresh US install with one sleep logged from 20 minutes ago (19:01) to now, then ended in the app with Woke up and Done at 7:21 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,520<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,520">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 20m to now” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 234,648<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,648">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 788,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 788,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
