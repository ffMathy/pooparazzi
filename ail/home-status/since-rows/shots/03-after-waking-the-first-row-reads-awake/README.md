# SinceRows · after waking the first row reads Awake

✅ **Holds.** Right after Woke up and Done, the first row read "Awake" over "&lt;1m · 5:21 PM" and the screen reader list read "Awake less than a minute, since 5:21 PM", 5:21 PM being the wake-up's time. Once the minute turned, the row read "1m · 5:21 PM", the clock minutes since the wake-up.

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
- a sleep started 20 minutes ago (5:01 PM), ended at 5:21 PM with Woke up and Done

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 20m to now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,497">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 234,647">

10. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,647">

11. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 234,647">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
