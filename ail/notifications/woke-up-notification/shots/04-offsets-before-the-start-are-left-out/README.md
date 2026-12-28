# WokeUpNotification · offsets before the start are left out

✅ **Holds.** After Woke up was tapped on the sleep notification, the expanded woke-up notification reads "Woke up at 10:19 PM", "Slept 6m · 10:13 PM – 10:19 PM" and its only button is "−5m" (drawn "−5M" by the system; the screen reader list reads "−5m · button"). There is no −10m or −15m.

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
- a running sleep started 5 minutes before the install (10:13 PM, logged at 10:18 PM), ended with Woke up at 10:19 PM
- notifications allowed for the app through its Settings

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 5m to now” at 600,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 5m to now” at 600,444">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “sleep 5m to now” at 630,452<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5m to now” at 630,452">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 52,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 160,450<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,450">

10. after: click at 158,198<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 158,198">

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

**The screen it ended on**, after: click at 286,114

<img src="final.png" width="512" alt="offsets before the start are left out: the final screen">
