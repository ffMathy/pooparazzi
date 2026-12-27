# WokeUpNotification · the selected offset tapped again goes back to the tapped time

✅ **Holds.** Woke up was tapped at 2:33 AM, and −10m had moved the notification to 2:23 AM with "✓ −10m" selected. After tapping "✓ −10m" once, it reads "Woke up at 2:33 AM", "Slept 21m · 2:12 AM – 2:33 AM", with the buttons −5m, −10m and −15m and no check on any of them (drawn in capitals, as the spec's look says).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the selected offset tapped again goes back to the tapped time
Given the woke-up notification moved with −10m
When the parent taps "✓ −10m"
Then it reads "Woke up at" the time Woke up was tapped again, with "−5m", "−10m" and "−15m"
```

**Test data**

- a fresh US install with a sleep started 20 minutes ago (2:12 AM), still running
- notifications allowed in the system settings
- the sleep ended with Woke up on its notification at 2:33 AM, then moved with −10m to 2:23 AM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 258,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 258,712">

4. after: click at 53,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 53,712">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

7. after: click at 159,193<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,193">

8. after: click at 281,116<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 281,116">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 286,114<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 286,114">

12. after: click at 77,201<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 77,201">

13. after: click at 286,114<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 286,114">

14. after: click at 113,201<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 113,201">

**The screen it ended on**, after: click at 119,201

<img src="final.png" width="512" alt="the selected offset tapped again goes back to the tapped time: the final screen">
