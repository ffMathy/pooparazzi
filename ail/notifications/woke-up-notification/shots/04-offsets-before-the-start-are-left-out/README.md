# WokeUpNotification · offsets before the start are left out

✅ **Holds.** After Woke up was tapped on the running-sleep notification, the expanded woke-up notification reads "Woke up at 8:44 AM", "Slept 6m · 8:38 AM – 8:44 AM", and its only button is "−5M" (read by the screen reader as "−5m"); there is no −10m or −15m. The sleep was logged as started 5 minutes before (8:38 at 8:43), and a minute passed before the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: offsets before the start are left out
Given notifications allowed, and a sleep started 5 minutes ago
When the parent taps Woke up on its notification
Then the woke-up notification has only the button "−5m"
```

**Test data**

- typed “sleep 5m to now”
- a running sleep started 5 minutes ago (Sat 26 Dec 08:38, logged at 08:43)
- notifications allowed for Pooparazzi in the system settings

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5m to now” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5m to now” at 600,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 5m to now” at 600,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5m to now” at 600,489">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 359,712">

7. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 359,712">

8. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 359,712">

9. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 8.1 s after click at 359,712">

10. 👁 watched, click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 258,712">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 53,712">

13. 👁 watched, click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 289,27">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: scroll down at 160,500<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 160,500">

16. 👁 watched, 1.1 s after click at 158,193<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 158,193">

17. 👁 watched, click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 281,116">

18. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 281,116">

19. 👁 watched, click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 53,712">

20. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 53,712">

21. 👁 watched, click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 258,712">

22. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 258,712">

23. 👁 watched, click at 286,114<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 286,114">

24. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 286,114">

25. 👁 watched, click at 77,201<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 77,201">

26. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 77,201">

27. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 77,201">

28. 👁 watched, click at 286,114<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 286,114">

29. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 286,114">

30. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 158,193

<img src="final.png" width="512" alt="offsets before the start are left out: the final screen">
