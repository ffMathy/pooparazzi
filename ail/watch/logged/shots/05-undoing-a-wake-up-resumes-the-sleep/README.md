# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the wake-up's Logged, Undone showed, then Main came back at 7:10 with the title "Asleep 10m" (spoken "Asleep, 10 minutes, since 7:00 AM") and the sleep edge button "Woke up" with 10m: the sleep is running again from its original start.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- typed “sleep 10m to now”
- a running sleep that started 10 minutes ago, at 7:00 AM (phone's Logs box: "sleep 10m to now", then New: US)
- that sleep ended on the watch with Woke up at 7:10 AM, then undone

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 3 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 950,712">

6. 👁 watched, click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 840,712">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: drag from 900,712 to 500,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 900,712 to 500,712">

9. after: click at 912,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 912,712">

10. after: click at 494,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 494,712">

11. after: type “sleep 10m to now” at 630,490<br>
   <img src="step-11.png" width="512" alt="step 11: after: type “sleep 10m to now” at 630,490">

12. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 359,712">

13. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 6.1 s after click at 359,712">

14. 👁 watched, click at 912,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 912,712">

15. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 912,712">

16. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 912,712">

17. 👁 watched, click at 227,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,480">

18. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,480">

19. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,480">

20. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,480">

21. after: click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 359,712">

22. after: click at 494,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 494,712">

23. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 359,712">

24. 👁 watched, click at 912,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 912,712">

25. after: click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 359,712">

26. after: click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 840,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,508">

29. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 227,508">

30. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 227,508">

31. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 227,508">

32. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.6 s after click at 227,508">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 950,712">

35. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 950,712">

36. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 950,712">

37. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 950,712">

38. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.6 s after click at 950,712">

39. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
