# WatchTime · the crown on main does nothing while awake

✅ **Holds.** With the baby awake on Main (7:25, "No feeds yet", "No diapers yet", "Start sleep" 1m, "Awake since 7:24 PM"), turning the crown changed nothing: Main still shows the same title, rows and sleep edge button, also after the stepped clock was advanced, and Time did not open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main does nothing while awake
Given the baby is awake on Main
When the parent turns the crown
Then Main stays as it was
```

**Test data**

- a sleep started at 6:54 PM and ended with Woke up at 7:24 PM (slept 30m), so the baby is awake on Main

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 950,712">

5. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 950,712">

6. 👁 watched, click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 950,712">

7. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 950,712">

8. 👁 watched, click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 950,712">

9. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 950,712">

10. 👁 watched, click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 950,712">

11. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 950,712">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 950,712">

14. 👁 watched, scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, scroll down at 227,345">

15. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after scroll down at 227,345">

16. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after scroll down at 227,345">

17. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after scroll down at 227,345">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 950,712">

21. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="the crown on main does nothing while awake: the final screen">
