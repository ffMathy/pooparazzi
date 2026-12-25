# EditSheet · nudges add up and back

✅ **Holds.** After tapping −5m once and +1m five times under Fell asleep, Fell asleep reads "1:00 PM" with no "was" beside it, and the duration row reads "Duration 1h 00m" with no "was" either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudges add up and back
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m and then +1m five times under Fell asleep
Then Fell asleep reads 1:00 PM again, with no "was", and "Duration 1h 00m"
```

**Test data**

- a sleep yesterday (Thu 24 Dec) from 1:00 PM to 2:00 PM, logged on a fresh US install

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.2 s after click at 359,712">

3. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.2 s after click at 359,712">

4. 👁 watched, click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 204,27">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 36,78">

8. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 36,78">

9. 👁 watched, click at 160,298<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,298">

10. 👁 watched, 0.6 s after click at 160,298<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 160,298">

11. 👁 watched, 1.1 s after click at 160,298<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,298">

12. 👁 watched, click at 52,235<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 52,235">

13. 👁 watched, 0.6 s after click at 52,235<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 52,235">

14. 👁 watched, 1.1 s after click at 52,235<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 52,235">

15. after: click at 36,78<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 36,78">

16. 👁 watched, 0.6 s after click at 195,235<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 195,235">

17. 👁 watched, 1.1 s after click at 195,235<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 195,235">

18. after: click at 195,235<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 195,235">

19. 👁 watched, 0.6 s after click at 195,235<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 195,235">

20. 👁 watched, 1.1 s after click at 195,235<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 195,235">

21. after: click at 195,235<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 195,235">

22. 👁 watched, 0.6 s after click at 195,235<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 195,235">

23. 👁 watched, 1.1 s after click at 195,235<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 195,235">

24. after: click at 195,235<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 195,235">

25. 👁 watched, 0.6 s after click at 195,235<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 195,235">

26. 👁 watched, 1.1 s after click at 195,235<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 195,235">

27. after: click at 195,235<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 195,235">

28. 👁 watched, 0.6 s after click at 195,235<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 195,235">

29. 👁 watched, 1.1 s after click at 195,235<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 195,235">

**The screen it ended on**, after: click at 195,235

<img src="final.png" width="512" alt="nudges add up and back: the final screen">
