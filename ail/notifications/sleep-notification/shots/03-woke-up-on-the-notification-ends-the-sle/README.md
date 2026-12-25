# SleepNotification · Woke up on the notification ends the sleep

✅ **Holds.** Tapping WOKE UP on the Asleep notification (20m, since 12:07 PM) removed it, and the shade showed "Woke up at 12:27 PM" with "Slept 20m" at 12:27 PM. Home now reads "Awake", 1m · 12:27 PM, and its sleep button reads "Start sleep".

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
- a fresh install (New: US) with an empty log and notifications allowed through the app's prompt
- a sleep started on Home at 12:27 PM and nudged 20 minutes back to 12:07 PM

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,490">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 53,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 159,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 159,500">

10. after: click at 159,185<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,185">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. after: click at 159,185<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,185">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 258,712">

16. after: click at 53,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 53,712">

17. after: click at 53,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 53,712">

18. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 258,712">

19. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 258,712">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. after: click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 258,712">

22. after: click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,641">

23. after: click at 234,648<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 234,648">

24. after: click at 956,498<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 956,498">

25. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 359,712">

26. 👁 watched, click at 159,429<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 159,429">

27. after: click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 359,712">

28. after: click at 288,23<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 288,23">

29. after: click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 159,641">

30. after: click at 159,378<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,378">

31. after: click at 52,592<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 52,592">

32. after: click at 195,592<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 195,592">

33. after: click at 234,648<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 234,648">

34. after: click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 258,712">

35. after: click at 286,114<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 286,114">

36. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 77,201">

37. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 77,201">

38. 👁 watched, click at 53,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 53,712">

**The screen it ended on**, after: click at 77,201

<img src="final.png" width="512" alt="Woke up on the notification ends the sleep: the final screen">
