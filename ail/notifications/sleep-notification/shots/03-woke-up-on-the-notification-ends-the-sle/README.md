# SleepNotification · Woke up on the notification ends the sleep

✅ **Holds.** After one tap on WOKE UP in the Asleep notification, that notification was gone and the shade showed "Woke up at 10:13 PM" at 10:13 PM, the time then. Home now reads "Awake" (&lt;1m · 10:13 PM), with the button "Start sleep".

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
- a sleep started 20 minutes ago (Sun 27 Dec 9:52 PM), still running, logged on a new US install
- notifications allowed for the app, through its Settings and the system's notification settings

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 600,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 600,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “sleep 20m to now” at 600,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 600,444">

5. after: click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 356,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 52,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 159,193<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,193">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 52,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 52,712">

13. after: click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 258,712">

14. after: click at 286,114<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 286,114">

15. after: click at 77,201<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 77,201">

16. after: click at 52,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 52,712">

17. after: click at 26,27<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Woke up on the notification ends the sleep: the final screen">
