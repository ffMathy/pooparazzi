# SinceRows · after waking the first row reads Awake

✅ **Holds.** After Woke up and Done on a sleep started 20 minutes earlier, the first row reads "Awake" over "&lt;1m · 2:36 AM", the wake-up's time and within its minute, and the screen reader list says "Awake less than a minute, since 2:36 AM".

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
- a running sleep started 20 minutes ago (2:16 AM), logged on a fresh US install
- the sleep ended at 2:36 AM with Woke up and Done, with the phone's clock stepped so the minute did not turn

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,497">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 234,647">

10. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,647">

11. 👁 watched, click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 359,712">

12. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.2 s after click at 359,712">

13. 👁 watched, click at 711,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 711,712">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. 👁 watched, 1.2 s after click at 159,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.2 s after click at 159,641">

16. 👁 watched, click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 234,647">

17. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 234,647">

18. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 234,647">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
