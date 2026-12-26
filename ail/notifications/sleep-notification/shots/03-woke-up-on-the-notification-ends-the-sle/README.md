# SleepNotification · Woke up on the notification ends the sleep

✅ **Holds.** After one tap on WOKE UP in the expanded "Asleep" notification (21m, since 8:14 AM), the "Asleep" notification went and the shade showed "Woke up at 8:35 AM", the time then. With the shade closed, Home reads "Awake", "1m · 8:35 AM", with the button "Start sleep".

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
- a new US install with a sleep started 20 minutes ago (8:14 AM), still running
- notifications allowed through the app's Settings ("Notifications are off" &gt; Allow notifications)

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,489">

5. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.7 s after click at 359,712">

6. 👁 watched, click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 258,712">

7. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 258,712">

8. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 258,712">

9. 👁 watched, click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 53,712">

10. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 53,712">

11. 👁 watched, click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 289,27">

12. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 289,27">

13. 👁 watched, scroll down at 160,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, scroll down at 160,500">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. 👁 watched, 1.1 s after click at 158,190<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 158,190">

16. 👁 watched, click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 281,116">

17. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 281,116">

18. 👁 watched, click at 53,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 53,712">

19. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 53,712">

20. 👁 watched, click at 26,27<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 26,27">

21. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.2 s after click at 26,27">

22. 👁 watched, click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 258,712">

23. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 258,712">

24. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 258,712">

25. 👁 watched, click at 286,114<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 286,114">

26. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 286,114">

27. 👁 watched, click at 77,201<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 77,201">

28. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 77,201">

29. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 77,201">

30. 👁 watched, click at 53,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 53,712">

31. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.2 s after click at 53,712">

32. 👁 watched, 2.2 s after click at 53,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.2 s after click at 53,712">

**The screen it ended on**, after: click at 158,190

<img src="final.png" width="512" alt="Woke up on the notification ends the sleep: the final screen">
