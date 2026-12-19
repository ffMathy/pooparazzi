# WakeUp · undoing a wake-up

❌ **Does not hold.** After tapping Undo on the "Woke up · 9:57 PM · Slept 20m" receipt, there is no "Undone" notice. The receipt still shows "Woke up", Home still reads "Awake" since 9:57 PM, and the sleep button reads "Start sleep · Awake since 9:57 PM". The spec says the sleep runs again: the Lamp reads "Asleep" since 9:37 PM and the sleep button reads "Woke up". The app also shows "Couldn't save · Tap to retry".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent taps Undo on its receipt
Then the notice reads "Undone"
And the sleep runs again: the Lamp reads "Asleep" since its start 20 minutes ago, and the sleep button "Woke up"
```

**Test data**

- a sleep logged from 9:37 PM (20 minutes before now, 9:57 PM), ended with Woke up

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. 👁 watched, 2.1 s after click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 363,712">

4. 👁 watched, 4.1 s after click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 363,712">

5. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 363,712">

6. 👁 watched, 8.1 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 363,712">

7. 👁 watched, wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1.5 s">

8. after: click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 363,712">

9. 👁 watched, 0.5 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 263,539">

10. 👁 watched, 0.9 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 263,539">

11. 👁 watched, 1.3 s after click at 263,539<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 263,539">

12. 👁 watched, 1.7 s after click at 263,539<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.7 s after click at 263,539">

13. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 263,539">

14. 👁 watched, click at 917,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 917,712">

15. 👁 watched, 0.5 s after click at 917,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after click at 917,712">

16. 👁 watched, 0.9 s after click at 917,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 917,712">

17. 👁 watched, 1.3 s after click at 917,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after click at 917,712">

18. 👁 watched, 1.7 s after click at 917,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after click at 917,712">

19. 👁 watched, 2.1 s after click at 917,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 917,712">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
