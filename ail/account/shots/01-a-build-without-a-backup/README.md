# Account · a build without a backup

✅ **Holds.** On a new install without a backup, Your baby came first with no Welcome or sign-in, and its hint read "Names and birth dates stay on this phone and your watch." After skipping the first run and opening Settings, Account reads "Backup isn't set up in this build. Everything is saved on this phone."; it isn't read as a button and tapping it did nothing. The Settings list, read to its end, has the sections Account, Baby, Appearance, Language, Watch, Notifications, What comes next and About, and no Family section.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a build without a backup
Given a new install of a build without a Firebase configuration
When the app opens
Then no Welcome and no sign-in is offered: Your baby comes first
And Your baby's hint reads "Names and birth dates stay on this phone and your watch."
When the parent skips the first run and opens Settings
Then Account reads "Backup isn't set up in this build. Everything is saved on this phone." and can't be tapped
And there is no Family section
```

**Test data**

- a new install (New: US) of the build without a backup, with no baby added and nothing logged

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.6 s after click at 359,712">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 4.6 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.6 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 7.6 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 7.6 s after click at 359,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,429">

9. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,429">

10. 👁 watched, click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 288,23">

11. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 288,23">

12. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 288,23">

13. 👁 watched, click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 289,27">

14. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 289,27">

15. 👁 watched, click at 159,123<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,123">

16. 👁 watched, 1.1 s after click at 159,123<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,123">

17. 👁 watched, scroll down at 640,120<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, scroll down at 640,120">

18. after: click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 359,712">

19. 👁 watched, 0.6 s after scroll down at 640,120<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after scroll down at 640,120">

20. 👁 watched, 1.1 s after scroll down at 640,120<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after scroll down at 640,120">

21. 👁 watched, scroll down at 640,120<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, scroll down at 640,120">

22. 👁 watched, 0.6 s after scroll down at 640,120<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after scroll down at 640,120">

23. 👁 watched, 1.1 s after scroll down at 640,120<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after scroll down at 640,120">

24. 👁 watched, scroll down at 640,120<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, scroll down at 640,120">

25. 👁 watched, 0.6 s after scroll down at 640,120<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after scroll down at 640,120">

26. 👁 watched, 1.1 s after scroll down at 640,120<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after scroll down at 640,120">

27. 👁 watched, 1.6 s after scroll down at 640,120<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after scroll down at 640,120">

**The screen it ended on**, after: scroll down at 640,120

<img src="final.png" width="512" alt="a build without a backup: the final screen">
