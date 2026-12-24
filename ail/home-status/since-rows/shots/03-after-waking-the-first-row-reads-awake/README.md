# SinceRows · after waking the first row reads Awake

✅ **Holds.** After ending the sleep with Woke up and Done, the first row reads "Awake" over "&lt;1m · 2:33 AM", the wake-up's time, and the screen reader list says "Awake less than a minute, since 2:33 AM".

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
- a sleep started 20 minutes before now (2:12 AM), ended with Woke up and Done at 2:33 AM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 359,712">

8. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 359,712">

9. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 359,712">

10. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 6.1 s after click at 359,712">

11. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 8.1 s after click at 359,712">

12. 👁 watched, click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,641">

13. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,641">

14. 👁 watched, click at 234,648<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 234,648">

15. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 234,648">

16. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 234,648">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
