# WokeUpNotification · an Earlier offset moves the wake-up

✅ **Holds.** Woke up was tapped at 2:31 AM ("Woke up at 2:31 AM", "Slept 21m · 2:10 AM – 2:31 AM"). After one tap on −10m the notification reads "Woke up at 2:21 AM" and "Slept 11m · 2:10 AM – 2:21 AM", 10 minutes earlier and 10 minutes less. Its buttons read "−5m", "✓ −10m" and "−15m" (drawn in capitals by the system, as the look says).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an Earlier offset moves the wake-up
Given the woke-up notification of a sleep that started 20 minutes ago
When the parent taps −10m on it
Then it reads "Woke up at" 10 minutes before the tap, and "Slept" 10 minutes less
And its buttons read "−5m", "✓ −10m" and "−15m"
```

**Test data**

- a fresh US install with a running sleep started 20 minutes ago, at 2:10 AM
- notifications allowed for the app in system settings
- the sleep ended with Woke up on its notification at 2:31 AM

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 258,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 0.6 s after click at 54,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 54,712">

9. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 54,712">

10. 👁 watched, 1.6 s after click at 54,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 54,712">

11. 👁 watched, click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 289,27">

12. after: click at 54,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 54,712">

13. after: scroll down at 159,500<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 159,500">

14. 👁 watched, 1.1 s after click at 159,193<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,193">

15. 👁 watched, 2.1 s after click at 159,193<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,193">

16. 👁 watched, click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 281,116">

17. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 281,116">

18. 👁 watched, click at 54,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 54,712">

19. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 54,712">

20. 👁 watched, click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 258,712">

21. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 258,712">

22. 👁 watched, click at 286,114<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 286,114">

23. 👁 watched, 0.8 s after click at 286,114<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.8 s after click at 286,114">

24. 👁 watched, click at 77,201<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 77,201">

25. 👁 watched, 0.8 s after click at 77,201<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.8 s after click at 77,201">

26. 👁 watched, click at 286,114<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 286,114">

27. 👁 watched, 0.8 s after click at 286,114<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.8 s after click at 286,114">

28. 👁 watched, click at 113,201<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 113,201">

29. 👁 watched, 0.8 s after click at 113,201<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.8 s after click at 113,201">

30. 👁 watched, 1.5 s after click at 113,201<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.5 s after click at 113,201">

**The screen it ended on**, after: click at 159,193

<img src="final.png" width="512" alt="an Earlier offset moves the wake-up: the final screen">
