# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the "Woke up at 11:38 PM, Slept 10m" Logged, Undone showed and then Main came back with the sleep running again: the title reads "Asleep 10m" (since 11:28 PM, clock 11:38) and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a new watch with no feeds or diapers logged
- a sleep started on the watch, its start set to 11:28 PM (10 minutes before the clock's 11:38 PM)
- that sleep ended with Woke up at 11:38 PM (Slept 10m), then undone

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: wait 4 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 4 s">

5. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 950,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 950,712">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 227,191<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,191">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: scroll down at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 227,400">

14. after: scroll up at 227,400<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll up at 227,400">

15. after: click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,508">

16. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 227,494">

17. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,494">

18. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 227,494">

19. after: click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,494">

20. after: click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 840,712">

21. after: click at 572,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 572,712">

22. after: click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,494">

23. after: wait 5 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 5 s">

24. after: click at 227,191<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,191">

25. after: scroll up at 227,400<br>
   <img src="step-25.png" width="512" alt="step 25: after: scroll up at 227,400">

26. after: click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,508">

27. after: click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 840,712">

28. after: wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1 s">

29. after: click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 950,712">

30. after: click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,508">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 950,712">

33. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 950,712">

34. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
