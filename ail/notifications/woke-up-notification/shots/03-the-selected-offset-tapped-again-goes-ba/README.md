# WokeUpNotification · the selected offset tapped again goes back to the tapped time

✅ **Holds.** After tapping "✓ −10m" once, the notification reads "Woke up at 12:35 PM", the time Woke up was tapped (the clock now shows 12:36 PM), with "Slept 21m · 12:14 PM – 12:35 PM". Its buttons are "−5m", "−10m" and "−15m", none with a check (drawn in capitals by the system, as the spec's look says).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the selected offset tapped again goes back to the tapped time
Given the woke-up notification moved with −10m
When the parent taps "✓ −10m"
Then it reads "Woke up at" the time Woke up was tapped again, with "−5m", "−10m" and "−15m"
```

**Test data**

- a sleep started 20 minutes before now, at 12:14 PM, still running (fresh US install)
- notifications allowed in the system settings
- Woke up tapped on the sleep notification at 12:35 PM, then moved with −10m

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 258,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 258,712">

4. after: click at 54,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 54,712">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: scroll down at 160,450<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,450">

7. after: click at 158,171<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 158,171">

8. after: click at 281,116<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 281,116">

9. after: click at 54,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 54,712">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 54,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 54,712">

12. after: click at 26,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 26,27">

13. after: click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 258,712">

14. after: click at 54,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 54,712">

15. after: click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,712">

16. after: click at 102,396<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 102,396">

17. after: click at 258,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 258,712">

18. after: click at 286,114<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 286,114">

19. after: click at 77,201<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 77,201">

20. after: click at 286,114<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 286,114">

21. after: click at 113,201<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 113,201">

**The screen it ended on**, after: click at 119,201

<img src="final.png" width="512" alt="the selected offset tapped again goes back to the tapped time: the final screen">
