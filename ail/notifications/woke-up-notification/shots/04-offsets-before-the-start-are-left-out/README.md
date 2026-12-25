# WokeUpNotification · offsets before the start are left out

✅ **Holds.** After tapping Woke up on the running-sleep notification, the expanded woke-up notification reads "Woke up at 12:37 PM", "Slept 6m · 12:31 PM – 12:37 PM", and its only offset button is "−5m" (drawn "−5M" by the system); there is no −10m or −15m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: offsets before the start are left out
Given notifications allowed, and a sleep started 5 minutes ago
When the parent taps Woke up on its notification
Then the woke-up notification has only the button "−5m"
```

**Test data**

- typed “sleep 5m to now”
- a running sleep started 5 minutes before now (12:31 PM, logged at 12:36 PM) on a new US install
- notifications switched on for Pooparazzi in the system settings

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 5m to now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5m to now” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 53,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 159,188<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,188">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. after: click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 258,712">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: click at 159,188<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,188">

16. after: click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,712">

17. after: click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 102,390">

18. after: click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 258,712">

19. after: click at 286,114<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 286,114">

20. after: click at 77,201<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 77,201">

**The screen it ended on**, after: click at 286,114

<img src="final.png" width="512" alt="offsets before the start are left out: the final screen">
