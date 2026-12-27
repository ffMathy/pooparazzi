# SleepNotification · Woke up within a minute cancels the sleep

✅ **Holds.** With the sleep running for under a minute ("&lt;1m · since 2:27 AM"), one tap on WOKE UP on its notification left the shade reading "No notifications", with no "Woke up at" notification. Home's sleep button now reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up within a minute cancels the sleep
Given notifications allowed, and a sleep started a few seconds ago
When the parent taps Woke up on its notification
Then the shade shows no notification, and Home's sleep button reads "Start sleep"
```

**Test data**

- a fresh US install with onboarding skipped, no baby name and no logs
- notifications allowed through the permission dialog
- a sleep started on Home at 2:27 AM, a few seconds before Woke up was tapped

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,378">

9. after: click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 258,712">

10. after: click at 710,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 710,712">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. after: click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 710,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

16. after: click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 830,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

18. after: click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 830,712">

19. after: click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 830,712">

20. after: click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 830,712">

21. after: click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="Woke up within a minute cancels the sleep: the final screen">
