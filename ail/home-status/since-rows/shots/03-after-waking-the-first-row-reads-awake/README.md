# SinceRows · after waking the first row reads Awake

✅ **Holds.** After ending the 20-minute sleep with Woke up and Done, the first row reads "Awake" over "&lt;1m · 12:49 AM" (12:49 AM is the wake-up time), and the screen reader list reads "Awake less than a minute, since 12:49 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- typed “sleep 20m”
- typed “sleep 20m to now”
- a sleep logged from 12:29 AM (20 minutes before now) still running on a new US install, then ended with Woke up and Done at 12:49 AM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 20m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: type “sleep 20m to now” at 640,519<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 20m to now” at 640,519">

7. after: click at 956,527<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 956,527">

8. after: type “sleep 20m to now” at 640,527<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “sleep 20m to now” at 640,527">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,641">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
