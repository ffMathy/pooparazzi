# SinceRows · after waking the first row reads Awake

✅ **Holds.** After ending the 20-minute sleep with Woke up and Done, the first row reads "Awake" over "&lt;1m · 3:09 AM", and the screen reader reads it "Awake less than a minute, since 3:09 AM · button".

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
- a sleep logged from 20 minutes before now, still running (New: US with "sleep 20m to now"), then ended in the app with Woke up and Done at 3:09 AM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 60,614<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 60,614">

3. after: type “sleep 20m” at 640,520<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 20m” at 640,520">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 20m” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 20m” at 640,526">

6. after: click at 363,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,711">

7. after: type “sleep 20m to now” at 640,520<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “sleep 20m to now” at 640,520">

8. after: click at 956,527<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 956,527">

9. after: type “sleep 20m to now” at 640,526<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “sleep 20m to now” at 640,526">

10. after: click at 363,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 363,711">

11. after: click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,641">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: click at 233,648<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 233,648">

14. after: click at 363,711<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 363,711">

15. after: click at 787,711<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 787,711">

16. after: click at 917,711<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 917,711">

**The screen it ended on**, after: click at 917,711

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
