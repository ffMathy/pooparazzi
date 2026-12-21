# SinceRows · after waking the first row reads Awake

✅ **Holds.** Row 1 reads "Awake" over "&lt;1m · 6:43 AM", the wake-up's time (the sleep ran 6:23 to 6:43). TalkBack reads it as "Awake less than a minute, since 6:43 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- typed “sleep 20m to now (running)”
- typed “sleep 20m to now”
- a sleep from 6:23 AM (20 minutes before now), ended in the app with Woke up and Done at 6:43 AM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now (running)” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now (running)” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 20m to now (running)” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now (running)” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: type “sleep 20m to now” at 640,527<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 20m to now” at 640,527">

7. after: click at 956,527<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 956,527">

8. after: type “sleep 20m to now” at 640,527<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “sleep 20m to now” at 640,527">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
