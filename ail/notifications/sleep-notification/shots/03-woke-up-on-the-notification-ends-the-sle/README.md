# SleepNotification · Woke up on the notification ends the sleep

✅ **Holds.** After one tap on WOKE UP in the "Asleep" notification (20m · since 6:08 PM), that notification was gone and the shade showed "Woke up at 6:30 PM", the time then (slept 22m, 6:08 PM – 6:30 PM). With the shade closed, Home reads "Awake", "&lt;1m · 6:30 PM", and its button reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up on the notification ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent taps Woke up on its notification
Then the "Asleep" notification goes, and the shade shows "Woke up at" the time now
And Home reads "Awake"
```

**Test data**

- typed “sleep 20m to now”
- a running sleep started 20 minutes before now (Fri 25 Dec 18:08), logged on a fresh US install
- notifications allowed for the app through its Settings and the system settings

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 600,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 600,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 600,497">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 258,712">

10. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 258,712">

11. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 258,712">

12. 👁 watched, click at 54,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 54,712">

13. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 54,712">

14. 👁 watched, click at 289,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 289,27">

15. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 289,27">

16. 👁 watched, scroll down at 160,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, scroll down at 160,500">

17. after: click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 359,712">

18. 👁 watched, 1.1 s after click at 159,188<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,188">

19. 👁 watched, click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 281,116">

20. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 281,116">

21. 👁 watched, click at 54,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 54,712">

22. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 54,712">

23. 👁 watched, click at 54,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 54,712">

24. 👁 watched, 1.2 s after click at 54,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.2 s after click at 54,712">

25. 👁 watched, click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 258,712">

26. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 258,712">

27. 👁 watched, click at 286,114<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 286,114">

28. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 286,114">

29. 👁 watched, click at 77,201<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 77,201">

30. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 77,201">

31. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 77,201">

32. 👁 watched, click at 54,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 54,712">

33. 👁 watched, 1.2 s after click at 54,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.2 s after click at 54,712">

34. 👁 watched, 2.2 s after click at 54,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.2 s after click at 54,712">

**The screen it ended on**, after: click at 159,188

<img src="final.png" width="512" alt="Woke up on the notification ends the sleep: the final screen">
