# SinceRows · after waking the first row reads Awake

✅ **Holds.** After Woke up and Done, the first row reads "Awake" over "&lt;1m · 10:05 AM", the wake-up's time, and the screen reader list reads "Awake less than a minute, since 10:05 AM".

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
- a sleep started 20 minutes ago (Sat 26 Dec 9:45 AM), ended at 10:05 AM with Woke up and Done

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 600,490">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: wait 10 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 10 s">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 234,647">

10. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 234,647">

11. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
