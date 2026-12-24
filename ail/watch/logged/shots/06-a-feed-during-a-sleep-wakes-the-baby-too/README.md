# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After tapping Food during the sleep, Logged read "Food at 7:12 AM" (the time then) over "Woke up too". It closed by itself after about five seconds, and Main's sleep edge button now reads "Start sleep" with the state "Awake since 7:12 AM", the same time as the feed ("Last feed, food, just now, at 7:12 AM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- typed “sleep 5m to now”
- a running sleep started 5 minutes before setup, at 7:06 AM, made on the phone with the Logs box 'sleep 5m to now' and New: US, and synced to the watch
- a food feed logged on the watch at 7:12 AM during that sleep

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: type “sleep 5m to now” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5m to now” at 600,490">

5. after: click at 956,498<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 956,498">

6. after: type “sleep 5m to now” at 600,497<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 5m to now” at 600,497">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 912,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,484">

11. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,484">

12. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,484">

13. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,484">

14. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,484">

15. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,484">

16. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,484">

17. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,484">

18. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.6 s after click at 227,484">

19. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,484">

20. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.6 s after click at 227,484">

21. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 227,484">

22. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.6 s after click at 227,484">

23. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
